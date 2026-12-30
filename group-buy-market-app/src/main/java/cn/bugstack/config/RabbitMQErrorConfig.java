package cn.bugstack.config;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.retry.MessageRecoverer;
import org.springframework.amqp.rabbit.retry.RepublishMessageRecoverer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class RabbitMQErrorConfig {

    // 定义统一的错误处理交换机和队列命名
    public static final String ERROR_EXCHANGE = "group_buy_market_error_exchange";
    public static final String ERROR_QUEUE = "group_buy_market_error_queue";
    public static final String ERROR_ROUTING_KEY = "error.team_success";

    /**
     * 核心组件：重试 3 次耗尽后的处理策略
     * 自动将失败消息转发到 group_buy_market_error_exchange
     */
    @Bean
    public MessageRecoverer republishMessageRecoverer(RabbitTemplate rabbitTemplate) {
        log.info("初始化 RabbitMQ 重试兜底策略，失败消息将发往: {}", ERROR_EXCHANGE);
        return new RepublishMessageRecoverer(rabbitTemplate, ERROR_EXCHANGE, ERROR_ROUTING_KEY);
    }

    // ================= 声明错误交换机、队列及绑定关系 =================

    @Bean
    public DirectExchange errorExchange() {
        // true 表示交换机持久化
        return new DirectExchange(ERROR_EXCHANGE, true, false);
    }

    @Bean
    public Queue errorQueue() {
        // true 表示队列持久化
        return new Queue(ERROR_QUEUE, true);
    }

    @Bean
    public Binding errorBinding(Queue errorQueue, DirectExchange errorExchange) {
        return BindingBuilder.bind(errorQueue).to(errorExchange).with(ERROR_ROUTING_KEY);
    }
}
