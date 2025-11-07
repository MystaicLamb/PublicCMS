/*
 * @Author: 抱着羊啃 1437670973@qq.com
 * @Date: 2025-11-07 13:51:17
 * @LastEditors: 抱着羊啃 1437670973@qq.com
 * @LastEditTime: 2025-11-07 13:51:25
 * @FilePath: \PublicCMS\publiccms-parent\publiccms-core\src\main\java\com\publiccms\common\base\AbstractAiService.java
 * @Description: 这是默认设置,请设置`customMade`, 打开koroFileHeader查看配置 进行设置: https://github.com/OBKoro1/koro1FileHeader/wiki/%E9%85%8D%E7%BD%AE
 */
package com.publiccms.common.base;

/**
 * AbstractAiService AI服务基类
 * 
 */
public abstract class AbstractAiService {
    /**
     * 生成文本
     * 
     * @param prompt 提示词
     * @return 生成的文本
     */
    public abstract String generateText(String prompt);
    
    /**
     * 提取摘要
     * 
     * @param content 内容
     * @return 摘要
     */
    public abstract String extractSummary(String content);
    
    /**
     * 推荐关键词
     * 
     * @param content 内容
     * @return 关键词数组
     */
    public abstract String[] recommendKeywords(String content);
    
    /**
     * 校正语法
     * 
     * @param content 内容
     * @return 校正后的内容
     */
    public abstract String correctGrammar(String content);
    
    /**
     * 优化标题
     * 
     * @param title 原标题
     * @param content 内容
     * @return 优化后的标题
     */
    public abstract String optimizeTitle(String title, String content);
}