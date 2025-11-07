package com.publiccms.controllers.admin.cms;

import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.publiccms.common.base.BaseController;
import com.publiccms.common.tools.CommonUtils;
import com.publiccms.logic.component.ContentDataAnalysisComponent;

/**
 * 内容数据分析控制器
 * 提供内容数据统计的API接口
 * 
 * @author Trae AI
 * @version 1.0
 */
@Controller
@RequestMapping("/cms/contentData")
public class CmsContentDataController extends BaseController {
    
    @Autowired
    private ContentDataAnalysisComponent contentDataAnalysisComponent;
    
    /**
     * 获取内容阅读量统计
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果
     */
    @RequestMapping("/views")
    @ResponseBody
    public long getContentViews(@RequestParam short siteId,
                                @RequestParam String contentId,
                                @RequestParam(required = false) Date startDate,
                                @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getContentViews(siteId, contentId, startDate, endDate);
    }
    
    /**
     * 获取内容UV统计
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果
     */
    @RequestMapping("/uv")
    @ResponseBody
    public long getContentUV(@RequestParam short siteId,
                             @RequestParam String contentId,
                             @RequestParam(required = false) Date startDate,
                             @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getContentUV(siteId, contentId, startDate, endDate);
    }
    
    /**
     * 获取内容IP访问数统计
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 统计结果
     */
    @RequestMapping("/ipViews")
    @ResponseBody
    public long getContentIpViews(@RequestParam short siteId,
                                  @RequestParam String contentId,
                                  @RequestParam(required = false) Date startDate,
                                  @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getContentIpViews(siteId, contentId, startDate, endDate);
    }
    
    /**
     * 获取内容平均停留时长
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 平均停留时长（秒）
     */
    @RequestMapping("/averageStayTime")
    @ResponseBody
    public long getAverageStayTime(@RequestParam short siteId,
                                   @RequestParam String contentId,
                                   @RequestParam(required = false) Date startDate,
                                   @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getAverageStayTime(siteId, contentId, startDate, endDate);
    }
    
    /**
     * 获取内容跳转路径统计
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 跳转路径统计结果
     */
    @RequestMapping("/jumpPaths")
    @ResponseBody
    public Map<String, Long> getJumpPaths(@RequestParam short siteId,
                                          @RequestParam String contentId,
                                          @RequestParam(required = false) Date startDate,
                                          @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getJumpPaths(siteId, contentId, startDate, endDate);
    }
    
    /**
     * 获取用户画像统计
     * 
     * @param siteId 站点ID
     * @param contentId 内容ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 用户画像统计结果
     */
    @RequestMapping("/userProfile")
    @ResponseBody
    public Map<String, Object> getUserProfile(@RequestParam short siteId,
                                              @RequestParam String contentId,
                                              @RequestParam(required = false) Date startDate,
                                              @RequestParam(required = false) Date endDate) {
        return contentDataAnalysisComponent.getUserProfile(siteId, contentId, startDate, endDate);
    }
}