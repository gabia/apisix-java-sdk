package com.gabia.cloud.apisix.annotation;

import com.gabia.cloud.apisix.extension.ApiSixComponentResolver;
import com.gabia.cloud.apisix.extension.ApiSixInfraExtension;
import com.gabia.cloud.apisix.extension.DotenvExtension;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.junit.jupiter.api.extension.ExtendWith;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@ExtendWith(value = {DotenvExtension.class, ApiSixInfraExtension.class, ApiSixComponentResolver.class})
public @interface ApiSixTest {}
