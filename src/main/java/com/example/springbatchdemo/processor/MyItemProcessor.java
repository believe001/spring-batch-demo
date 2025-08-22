package com.example.springbatchdemo.processor;

import com.example.springbatchdemo.pojo.BlogInfo;
import org.springframework.batch.item.validator.ValidatingItemProcessor;
import org.springframework.batch.item.validator.ValidationException;

/**
 * @description: Process对数据进行处理
 * @author CaptonLiu
 * @date 2025/8/24 23:14
 * @version 1.0
 */
public class MyItemProcessor extends ValidatingItemProcessor<BlogInfo> {
    @Override
    public BlogInfo process(BlogInfo item) throws ValidationException {
        /**
         * 需要执行super.process(item)才会调用自定义校验器
         */
        super.process(item);
        /**
         * 对数据进行简单的处理
         */
        if (item.getBlogItem().equals("springboot")) {
            item.setBlogTitle("处理为正确的字符串");
        } else {
            item.setBlogTitle("未知系列");
        }
        return item;
    }
}
