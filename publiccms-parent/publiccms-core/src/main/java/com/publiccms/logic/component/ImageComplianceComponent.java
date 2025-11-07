package com.publiccms.logic.component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.publiccms.common.tools.CommonUtils;

/**
 * 图片合规检测组件
 * 
 * @author PublicCMS
 */
@Component
public class ImageComplianceComponent {

    private static final Pattern IMAGE_PATTERN = Pattern.compile("<img[^>]+src=[\"']([^\"']+)[\"'][^>]*>");

    /**
     * 检查图片是否违规
     * 
     * @param imageUrl
     * @return 违规信息列表
     */
    public List<String> checkImage(String imageUrl) {
        List<String> violations = new ArrayList<>();
        // TODO: 实现图片违规识别逻辑
        // 这里可以集成第三方图片识别API，如阿里云、腾讯云等
        return violations;
    }

    /**
     * 从HTML文本中提取图片URL
     * 
     * @param html
     * @return 图片URL列表
     */
    public List<String> extractImageUrls(String html) {
        List<String> imageUrls = new ArrayList<>();
        if (CommonUtils.notEmpty(html)) {
            Matcher matcher = IMAGE_PATTERN.matcher(html);
            while (matcher.find()) {
                imageUrls.add(matcher.group(1));
            }
        }
        return imageUrls;
    }

    /**
     * 检查HTML文本中的所有图片是否违规
     * 
     * @param html
     * @return 违规信息列表
     */
    public List<String> checkImagesInHtml(String html) {
        List<String> violations = new ArrayList<>();
        List<String> imageUrls = extractImageUrls(html);
        for (String imageUrl : imageUrls) {
            List<String> imageViolations = checkImage(imageUrl);
            if (CommonUtils.notEmpty(imageViolations)) {
                violations.addAll(imageViolations);
            }
        }
        return violations;
    }

    /**
     * 检查HTML文本中的所有图片是否违规
     * 
     * @param html
     * @return 是否包含违规图片
     */
    public boolean containsViolationImages(String html) {
        List<String> imageUrls = extractImageUrls(html);
        for (String imageUrl : imageUrls) {
            List<String> imageViolations = checkImage(imageUrl);
            if (CommonUtils.notEmpty(imageViolations)) {
                return true;
            }
        }
        return false;
    }
}