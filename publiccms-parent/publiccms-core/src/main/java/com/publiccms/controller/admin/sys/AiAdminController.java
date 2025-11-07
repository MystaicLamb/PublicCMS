package com.publiccms.controller.admin.sys;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.publiccms.common.base.AbstractAiService;
import com.publiccms.common.base.SimpleAiService;
import com.publiccms.common.constants.CommonConstants;
import com.publiccms.entities.sys.SysSite;
import com.publiccms.entities.sys.SysUser;

/**
 * AiAdminController AI工具控制器
 * 
 */
@Controller
@RequestMapping("aiTool")
public class AiAdminController {
    private AbstractAiService aiService = new SimpleAiService();
    
    /**
     * 生成文本
     * 
     * @param site
     * @param admin
     * @param prompt
     * @return
     */
    @RequestMapping("generateText")
    @ResponseBody
    public Map<String, Object> generateText(@RequestAttribute SysSite site, @SessionAttribute SysUser admin,
            @RequestParam String prompt) {
        Map<String, Object> result = new HashMap<>();
        try {
            String text = aiService.generateText(prompt);
            result.put(CommonConstants.SUCCESS, true);
            result.put("text", text);
        } catch (Exception e) {
            result.put(CommonConstants.SUCCESS, false);
            result.put(CommonConstants.MESSAGE, e.getMessage());
        }
        return result;
    }
    
    /**
     * 提取摘要
     * 
     * @param site
     * @param admin
     * @param content
     * @return
     */
    @RequestMapping("extractSummary")
    @ResponseBody
    public Map<String, Object> extractSummary(@RequestAttribute SysSite site, @SessionAttribute SysUser admin,
            @RequestParam String content) {
        Map<String, Object> result = new HashMap<>();
        try {
            String summary = aiService.extractSummary(content);
            result.put(CommonConstants.SUCCESS, true);
            result.put("summary", summary);
        } catch (Exception e) {
            result.put(CommonConstants.SUCCESS, false);
            result.put(CommonConstants.MESSAGE, e.getMessage());
        }
        return result;
    }
    
    /**
     * 推荐关键词
     * 
     * @param site
     * @param admin
     * @param content
     * @return
     */
    @RequestMapping("recommendKeywords")
    @ResponseBody
    public Map<String, Object> recommendKeywords(@RequestAttribute SysSite site, @SessionAttribute SysUser admin,
            @RequestParam String content) {
        Map<String, Object> result = new HashMap<>();
        try {
            String[] keywords = aiService.recommendKeywords(content);
            result.put(CommonConstants.SUCCESS, true);
            result.put("keywords", keywords);
        } catch (Exception e) {
            result.put(CommonConstants.SUCCESS, false);
            result.put(CommonConstants.MESSAGE, e.getMessage());
        }
        return result;
    }
    
    /**
     * 校正语法
     * 
     * @param site
     * @param admin
     * @param content
     * @return
     */
    @RequestMapping("correctGrammar")
    @ResponseBody
    public Map<String, Object> correctGrammar(@RequestAttribute SysSite site, @SessionAttribute SysUser admin,
            @RequestParam String content) {
        Map<String, Object> result = new HashMap<>();
        try {
            String corrected = aiService.correctGrammar(content);
            result.put(CommonConstants.SUCCESS, true);
            result.put("corrected", corrected);
        } catch (Exception e) {
            result.put(CommonConstants.SUCCESS, false);
            result.put(CommonConstants.MESSAGE, e.getMessage());
        }
        return result;
    }
    
    /**
     * 优化标题
     * 
     * @param site
     * @param admin
     * @param title
     * @param content
     * @return
     */
    @RequestMapping("optimizeTitle")
    @ResponseBody
    public Map<String, Object> optimizeTitle(@RequestAttribute SysSite site, @SessionAttribute SysUser admin,
            @RequestParam String title, @RequestParam(required = false) String content) {
        Map<String, Object> result = new HashMap<>();
        try {
            String optimized = aiService.optimizeTitle(title, content != null ? content : "");
            result.put(CommonConstants.SUCCESS, true);
            result.put("optimized", optimized);
        } catch (Exception e) {
            result.put(CommonConstants.SUCCESS, false);
            result.put(CommonConstants.MESSAGE, e.getMessage());
        }
        return result;
    }
}