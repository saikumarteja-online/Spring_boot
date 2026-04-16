package com.skt.demo.commandLineRunner;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class SpringBootRunnerWithInputData implements CommandLineRunner {
    @Value("${my.info.product.id}")
    private String prodId;
    @Value("${my.info.product.code}")
    private String prodCode;
    @Value("${my.info.product.model-version}")
    private double modelver;
    @Value("${my.info.product.release_dtl_enable}")
    private boolean isDetEnable;
    @Value("${my.info.product.start-key}")
    private char startKey;



    @Override
    public void run(String... args) throws Exception {
        System.out.println(this);
    }


}
