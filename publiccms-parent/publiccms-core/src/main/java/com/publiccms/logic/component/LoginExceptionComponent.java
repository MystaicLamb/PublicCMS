package com.publiccms.logic.component;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.time.DateUtils;
import org.springframework.stereotype.Component;

import com.publiccms.common.tools.CommonUtils;
import com.publiccms.entities.log.LogLogin;
import com.publiccms.logic.service.log.LogLoginService;

import jakarta.annotation.Resource;

/**
 * 登录异常检测组件
 * 
 * @author PublicCMS
 */
@Component
public class LoginExceptionComponent {

    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final int LOCK_DURATION_MINUTES = 15;

    private Map<String, FailedLoginAttempt> failedAttemptsMap = new ConcurrentHashMap<>();

    @Resource
    private LogLoginService logLoginService;

    /**
     * 记录登录失败尝试
     * 
     * @param username
     * @param ip
     */
    public void recordFailedAttempt(String username, String ip) {
        String key = username + ":" + ip;
        FailedLoginAttempt attempt = failedAttemptsMap.get(key);
        if (attempt == null) {
            attempt = new FailedLoginAttempt();
            failedAttemptsMap.put(key, attempt);
        }
        attempt.incrementAttempts();
        attempt.setLastAttemptTime(new Date());
    }

    /**
     * 检查是否存在异常登录行为
     * 
     * @param username
     * @param ip
     * @return 是否异常
     */
    public boolean checkExceptionalLogin(String username, String ip) {
        // 检查最近5分钟内的失败登录次数
        Date startTime = DateUtils.addMinutes(new Date(), -5);
        List<LogLogin> failedLogins = logLoginService.getPage(null, null, startTime, null, null, null, false, username, ip, null, 1, MAX_FAILED_ATTEMPTS).getList();
        return failedLogins.size() >= MAX_FAILED_ATTEMPTS;
    }

    /**
     * 检查IP是否被锁定
     * 
     * @param username
     * @param ip
     * @return 是否被锁定
     */
    public boolean isIpLocked(String username, String ip) {
        String key = username + ":" + ip;
        FailedLoginAttempt attempt = failedAttemptsMap.get(key);
        if (attempt != null) {
            if (attempt.getAttempts() >= MAX_FAILED_ATTEMPTS) {
                Date lockUntil = DateUtils.addMinutes(attempt.getLastAttemptTime(), LOCK_DURATION_MINUTES);
                return new Date().before(lockUntil);
            }
        }
        return false;
    }

    /**
     * 重置登录失败尝试
     * 
     * @param username
     * @param ip
     */
    public void resetFailedAttempts(String username, String ip) {
        String key = username + ":" + ip;
        failedAttemptsMap.remove(key);
    }

    /**
     * 失败登录尝试记录
     */
    private static class FailedLoginAttempt {
        private int attempts;
        private Date lastAttemptTime;

        public int getAttempts() {
            return attempts;
        }

        public void setAttempts(int attempts) {
            this.attempts = attempts;
        }

        public Date getLastAttemptTime() {
            return lastAttemptTime;
        }

        public void setLastAttemptTime(Date lastAttemptTime) {
            this.lastAttemptTime = lastAttemptTime;
        }

        public void incrementAttempts() {
            this.attempts++;
        }
    }
}