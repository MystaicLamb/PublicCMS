package com.publiccms.common.base;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * SimpleAiService 简单AI服务实现
 * 
 */
public class SimpleAiService extends AbstractAiService {
    private static final Random RANDOM = new Random();
    
    @Override
    public String generateText(String prompt) {
        // 模拟文本生成
        return "这是AI生成的文本内容：" + prompt + "。" + 
               "AI可以帮助您快速生成初稿，提高内容创作效率。";
    }
    
    @Override
    public String extractSummary(String content) {
        // 模拟摘要提取
        if (content.length() <= 100) {
            return content;
        }
        return content.substring(0, 100) + "...";
    }
    
    @Override
    public String[] recommendKeywords(String content) {
        // 模拟关键词推荐
        List<String> keywords = new ArrayList<>();
        keywords.add("AI");
        keywords.add("内容创作");
        keywords.add("PublicCMS");
        keywords.add("编辑器");
        
        // 随机添加一些关键词
        String[] randomKeywords = {"技术", "创新", "效率", "智能", "优化"};
        for (int i = 0; i < 2; i++) {
            keywords.add(randomKeywords[RANDOM.nextInt(randomKeywords.length)]);
        }
        
        return keywords.toArray(new String[0]);
    }
    
    @Override
    public String correctGrammar(String content) {
        // 模拟语法校正
        return content.replace("的的", "的").replace("地地", "地").replace("得得", "得") + 
               "【AI语法校正已完成】";
    }
    
    @Override
    public String optimizeTitle(String title, String content) {
        // 模拟标题优化
        return "[AI优化] " + title + " - 提升SEO友好度";
    }
}