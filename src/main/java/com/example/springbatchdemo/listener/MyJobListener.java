package com.example.springbatchdemo.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;

/**
 * @description: 监听Job执行情况，实现JobExecutorListener，且在配置类里，Job的Bean上绑定该监听器
 * @author CaptonLiu
 * @date 2025/8/24 23:14
 * @version 1.0
 */
public class MyJobListener implements JobExecutionListener {

    private Logger logger = LoggerFactory.getLogger(MyJobListener.class);

    @Override
    public void beforeJob(JobExecution jobExecution) {
        logger.info("job 开始, id={}", jobExecution.getJobId());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        logger.info("job 结束, id={}", jobExecution.getJobId());
    }
}
