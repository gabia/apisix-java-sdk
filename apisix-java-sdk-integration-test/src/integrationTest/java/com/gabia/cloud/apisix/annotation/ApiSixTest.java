package com.gabia.cloud.apisix.annotation;

import com.gabia.cloud.apisix.fixture.ApiSixComponentResolver;
import com.gabia.cloud.apisix.fixture.ApiSixInfraExtension;
import com.gabia.cloud.apisix.fixture.DotenvExtension;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.junit.jupiter.api.extension.ExtendWith;

/**
 * 직렬화 구현 Extension(Jackson2/Jackson3ApiSixExtension)은 classpath의 serializer fixture가
 * JUnit extension 자동 감지(junit-platform.properties)로 등록한다.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@ExtendWith(value = {DotenvExtension.class, ApiSixInfraExtension.class, ApiSixComponentResolver.class})
public @interface ApiSixTest {}
