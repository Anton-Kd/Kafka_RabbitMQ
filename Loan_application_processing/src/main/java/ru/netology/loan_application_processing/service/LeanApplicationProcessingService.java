package ru.netology.loan_application_processing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import ru.netology.loan_application.event.CreditDecisionEvent;
import ru.netology.loan_application.event.CreditEvent;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class LeanApplicationProcessingService {

    private final RabbitTemplate rabbitTemplate;
    @Value("${spring.rabbitmq.queue.name}")
    private String messageQueue;

    @KafkaListener(topics = "${spring.kafka.template.default-topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void processApplication(CreditEvent event) {
        BigDecimal monthlyPayment = event.getLoanAmount().divide(BigDecimal
                .valueOf(event.getLoanTerm()), 2, RoundingMode.HALF_UP);
        BigDecimal totalMonthlyPayment = monthlyPayment.add(event.getCreditLoan());
        Boolean approved = totalMonthlyPayment.compareTo(event.getUserIncome().multiply(BigDecimal.valueOf(0.5))) < 0;

        CreditDecisionEvent decision = new CreditDecisionEvent(event.getId(), approved);
        rabbitTemplate.convertAndSend(messageQueue, decision);


    }
}

