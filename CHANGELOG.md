## [4.1.1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/4.1.0...4.1.1) (2026-12-03)

### Bug Fixes

* 식별자로 Admin API 경로를 벗어나 다른 자원·호스트로 요청이 전송되는 문제 수정 ([299e361](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/299e36180bcd5fdf7fae95486b1b1617df8bbccb)), closes [#2](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/issues/2)
* 조회한 Route · Upstream 을 다시 적용하면 미지정 값이 primitive 기본값으로 저장되는 문제 수정 ([6b27990](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6b279907fcd5e4e4df75d5e512bdd6a6ba0076c9))

# [4.1.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/4.0.1...4.1.0) (2026-12-01)


### Bug Fixes

* **deps:** update jackson monorepo ([d967f13](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/d967f13920dc951ed6567f01cf4ad7276da13257))


### Features

* add fault-injection plugin ([4999504](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/499950408a262f95926969478b42885dbe0fc1be))

## [4.0.1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/4.0.0...4.0.1) (2026-10-27)


### Bug Fixes

* expose jackson-annotations as api ([a28815c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/a28815ca25f87c766ab7802eb62c46ae78c2f945))

# [4.0.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.6.0...4.0.0) (2026-10-27)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.3 ([cbe04e5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/cbe04e5ba34a340d22c3900660989930f9ed5721))
* **deps:** update dependency org.mockito:mockito-bom to v5.24.0 ([608c463](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/608c4631b8aba88098b1d5bbe50a4508091988eb))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.19 ([4f0f77c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/4f0f77c588be89c97c26d46816c305f9d1104d1d))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.20 ([76ab268](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/76ab268f524884e18971ef815d65dcc300d3e070))
* **deps:** update dependency tools.jackson:jackson-bom to v3.2.4 ([1b7fb48](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1b7fb4851a521850519fd7db95fe3e4befc4cc92))
* **deps:** update jackson monorepo ([bf23cbd](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/bf23cbddd8ecba7b36af5b94d4fd8338025d9ca8))


### Features

* jackson ([a34c3f7](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/a34c3f7a26c1ad6853e7e62b6bedc23113af5c04)), closes [cloud/system/system_common_issue_wiki#1138](https://gitlab.gabia.com/cloud/system/system_common_issue_wiki/issues/1138)
* remove cloudlog ([ed99738](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/ed99738bc1daa8ee62ca325c70272eacfbc195b3))
* remove s3gateway sdk ([e528a4d](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/e528a4d5bc65ff5cc0752b3e76072c9e7257a33d))


### BREAKING CHANGES

* jackson2와 jackson3 분리 지원

# [3.6.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.5.0...3.6.0) (2026-09-04)


### Features

* add attach-consumer-label plugin ([3f11a4c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/3f11a4cdaee22e546377b0fd54756f0c8e3541a1))
* add cloud-s3 plugin configuration ([6035fa8](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6035fa8e9ee2114f90289e851f31f4394320b1bf))
* add timeout ([4052251](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/40522515a63bfc34b85d5db092d6eca20db3e518))

# [3.5.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.4.0...3.5.0) (2026-09-01)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.2 ([076b161](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/076b161e7921f9679ba3fac0d60ef1d62b33dfab))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3.3.0 ([8d4af54](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/8d4af541c90b7f0587772e892cc852b7e4105d9e))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3.4.0 ([f9d50dd](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/f9d50dd0d67773bcbe4fbc846232cfc79085c197))
* **deps:** update dependency org.jspecify:jspecify to v1.0.1 ([6e962e0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6e962e074bfc291a0d437ab3e71e4eb7ae84dcfe))
* 빈 응답 값을 파싱하다 오류나는 문제 수정 ([b6e1fa6](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/b6e1fa670efa75fe8fc0641e409b67b1c5cfae31))


### Features

* aws-sigv4-auth 플러그인 만료 시각 필드 추가 ([8fb5ff5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/8fb5ff5ac882f32cedd87f56a322f6e8f47b9a41))
* **cloudlog:** 플러그인 이름 표준화 ([0535e2a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/0535e2abed4e2cdc270a816d389bf474fd98b262))
* gcloud-changelog 플러그인 메타데이터 정의 ([524333c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/524333c853b47d84804d95e6d3cd51768508121a))

# [3.4.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.3.0...3.4.0) (2026-08-14)


### Features

* add apisix-gcloud-cloudlog-gateway to bom ([b07ccca](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/b07ccca02267e846631f487852a03db7e0e9f474))

# [3.3.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.2.0...3.3.0) (2026-08-14)


### Bug Fixes

* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3 ([3cfd2e3](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/3cfd2e337cbaa1161ffd407b19ca38fef85dba7d))


### Features

* consumer_dispatch 제공하는 gcloud-cloudlog-gateway ([4f478a5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/4f478a5bd4895ee5292a41cea2ab8d0254f41339))
* real-ip 플러그인 추가 ([1ff6e64](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1ff6e649fe79bf650427cd15b4c00c269fc24c98))
* s3 metrics logger ([8dc1116](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/8dc1116eec26e2c1ecbe3bff84a3e1f9e6999149))

# [3.2.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.1.0...3.2.0) (2026-07-16)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.3 ([e788d20](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/e788d206a57fc44ffc3b280098c51165d022ddee))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.0 ([1ad5e04](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1ad5e04827bacc5a2fcb09b6d9276cf3e80fb43e))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.1 ([a21cc2e](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/a21cc2ee044b1f90510347891a993494e5ad9d2e))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.18 ([72bffea](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/72bffeaba43c141cf386012d4d7bcf2d903e93c7))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v2 ([71f9d2a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/71f9d2a141ed8518c71f2d13d61c511cda79685d))
* **deps:** update spring boot ([021556a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/021556ad3bf5ac8f3e7e82547bbc163465dd59d4))
* request body plugins 필드가 비었을 때 직렬화 가능하도록 수정 ([85d899a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/85d899a6c6b13b8b11c5b940415e9c68475563f3))


### Features

* gabiacloud_consumer_dispatch 플러그인 추가 ([44720dc](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/44720dce8328a30f7bea17f6da877362cf4c1cf2))
* key-auth 플러그인 추가 ([518272f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/518272f24ad5ae5d904617867c28d74d420a38cf))

# [3.1.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.0.3...3.1.0) (2026-04-22)


### Features

* add Spring Boot 3/4 starter modules ([71ae8c6](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/71ae8c6164b6b85601af622eb1809ef032f5bd12)), closes [cloud/system/system_common_issue_wiki#1075](https://gitlab.gabia.com/cloud/system/system_common_issue_wiki/issues/1075)

## [3.0.3](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.0.2...3.0.3) (2026-04-09)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.1 ([64b14f0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/64b14f0c5b1c39221bf863104404d8d28cf42c1a))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.2 ([f509d7f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/f509d7ffa6a7ec2d848ffdeef9b82c39574a157d))
* **deps:** update dependency io.github.resilience4j:resilience4j-retry to v2.4.0 ([ad0271e](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/ad0271ec702da625b6f26c8c57420eaf713b6917))
* **deps:** update dependency org.mockito:mockito-bom to v5.22.0 ([1af8fa1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1af8fa1b057477500bd0921b5825e7fb668095a4))
* **deps:** update dependency org.mockito:mockito-bom to v5.23.0 ([1b9915f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1b9915f322f3445814246954081d2e0f319110b7))

## [3.0.2](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.0.1...3.0.2) (2026-01-29)


### Bug Fixes

* apisix에서 roles가 빈 오브젝트 형식으로 들어오는 경우도 역직렬화할 수 있도록 수정 ([192713a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/192713a8e927004a682a90c75f29652389ca3e83))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.0 ([203c7d9](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/203c7d9d96a6e3805662f6344dce2b2af47f1643))

## [3.0.1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/3.0.0...3.0.1) (2026-01-16)


### Bug Fixes

* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v2 ([0d7982c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/0d7982c081cdce7d23ff45f4511200aa6665c5fc))
* **deps:** update dependency org.mockito:mockito-bom to v5.21.0 ([95c10f6](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/95c10f66c83562a13cf43419323148ff5927940f))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v1.21.4 ([65c69f5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/65c69f5615471e3b37d9d6b215f2a36ce8db5f08))
* retry config builder 제네릭 수정 ([02c597e](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/02c597eb2320ba9a57d8eee7d17609acc48f26e9))

# [3.0.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.4.0...3.0.0) (2025-12-12)


### Bug Fixes

* add missing labels field ([1f26baa](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1f26baa5f4444cd8575f4479acf6f0d7bfe7717e))


### Features

* add apisix-java-sdk-bom ([6f46a5d](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6f46a5d15d78b7c5ac562b9d96631cb1b546ca51))
* add equals and hashcode ([8f48ef7](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/8f48ef70ee1b32dae1bc98fadd3d85b39b58cd8a))
* change instant to zoneddatetime ([e5f6270](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/e5f62708d83bd94ebbce6d272fbf447dcea0dc4f))
* labelable이 NonNull하게 수정 ([399c73d](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/399c73d1515ac0d4d46d4eeb90f19cc5d933e3c8))
* remove final ([b9024d5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/b9024d50f29f47f81bfc1a0160e396cbf1db662d))


### BREAKING CHANGES

* model final 키워드 수정

See merge request cloud/system/common-lib/apisix-java-sdk!82
* 모델 데이터 타입 변경

See merge request cloud/system/common-lib/apisix-java-sdk!81
* 인터페이스 Nullability 변경

See merge request cloud/system/common-lib/apisix-java-sdk!78

# [2.4.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.3.0...2.4.0) (2025-12-02)


### Features

* apisix-java-sdk-resilience4j 모듈 추가 ([4370c69](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/4370c692986dca0038c778ef9a9c7822af106670))
* ApisixRequestExecutor에서 HttpClient를 직접 사용하지 않고 Processor를 사용하도록 수정 ([0e6fbd1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/0e6fbd16b94a5c94fc9876f2d2d979434d4f755d)), closes [cloud/system/system_common_issue_wiki#917](https://gitlab.gabia.com/cloud/system/system_common_issue_wiki/issues/917)

# [2.3.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.2.1...2.3.0) (2025-11-22)


### Features

* AwsSigv4AuthPluginConfiguration에 alias 필드 추가 ([e67732f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/e67732ffd2d7b898b2c4c8c6aa917a9e2320c7a1))

## [2.2.1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.2.0...2.2.1) (2025-11-13)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.20.1 ([3528b0e](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/3528b0e11c60f7b95f00d9e4f92522aa4e4cfffe))
* RouteRequest의 from 메서드를 static으로 수정 ([f6711f7](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/f6711f74fa54fb7b3703408f14adc21a7621e547))

# [2.2.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.1.0...2.2.0) (2025-10-28)


### Features

* gcloud-tenant-injector 필드 변경 ([3a78ad2](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/3a78ad2f8732941bcf2ad2dfd69d2b8b0a40d0d8))

# [2.1.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/2.0.0...2.1.0) (2025-10-27)


### Features

* add gcloud-tenant-injector ([07d9f90](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/07d9f9004b1c469b57861960ed927209028d05e0))
* add mmdb-lookup ([53ae158](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/53ae15822c4af6ffedc4560c599a0c522ff87e8e))
* add s3-metrics ([1a3280b](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1a3280b9db911307ece668d7255258a4c4e2770d))

# [2.0.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/1.1.0...2.0.0) (2025-10-27)


### Bug Fixes

* **deps:** Upgrade junit to 6.0.0 ([cd6fe85](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/cd6fe850604875537c8e92139a0da5749aa7143b))


### Features

* limit-count 플러그인 추가 ([59beca9](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/59beca93a09e6b221e99c9f766ff67db362ff3ff))
* 엔티티가 없는 경우 null을 반환하도록 수정 ([6778cb1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6778cb1228954630ef5dd9c70e0a8d0fba10689f))


### BREAKING CHANGES

* API가 null을 반환함

See merge request cloud/system/common-lib/apisix-java-sdk!54

# [1.1.0](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/compare/1.0.0...1.1.0) (2025-09-24)


### Bug Fixes

* AwsSigv4AuthPluginConfiguration 필드를 nullable로 수정 ([83a87ca](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/83a87cad34b043098cf3355d1feaff819907fe98))
* 필드가 없는 PluginConfiguration도 직렬화되도록 설정 ([ceefd67](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/ceefd67efa76c0117f5c3d3bf920fe9e5fe329fa))


### Features

* add gcloud-changelog plugin metadata configuration ([beae8af](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/beae8af88a4402fcd494439f79f069446f60cfe0))
* add global rule api ([6372bc1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6372bc1ccbfd2a317237bd97562ae054c0fcf51f))
* add plugin metadata api ([7040059](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/704005908dc61d510a93321f60f63e43244794c1))

# 1.0.0 (2025-09-15)


### Bug Fixes

* add json include non empty ([c96b80f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/c96b80fdc3c0a2f77e18f75a17fb5600b7bffc6d))
* change jackson dependency ([03ee9c9](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/03ee9c90c5410da1764f34c43af90f548e42aeb0))
* collection 필드의 값이 존재하지 않을 경우 빈 collection으로 초기화되도록 수정 ([1b2bc47](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/1b2bc4755499a472bd7c327002b704be4fcb3918))
* credential data model ([de81944](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/de81944a4cef5601270acfb9f1ff676242b77887))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.19.2 ([f7c1115](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/f7c111560db62246ef3e277a28597fafd0c8d833))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.20.0 ([9617c56](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/9617c562732e732e2cfa35e4d5555f5ea047254c))
* **deps:** update dependency org.junit:junit-bom to v5.13.3 ([b34b930](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/b34b9309cc8f6a5a4c0e4096142fe80c1b245f60))
* **deps:** update dependency org.junit:junit-bom to v5.13.4 ([a117f58](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/a117f58ff536d026d94aaeee1e359dd3073306ba))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v1.21.3 ([59b7b68](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/59b7b68ad9df271e1a73b993d0ff9b7f6cc031f7))
* route parameter 수정 ([2a48203](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/2a4820335939800d1db4d889d0c1cdafe3d5ea67))
* typo ip-restriction plugin name ([7873215](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/7873215351b534a9ae3e50326347cc4b4df6a4d0))
* upstream api 잘못된 uri 수정 ([7601d58](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/7601d58ec5bb667d086984e09ff939d57cc13d51))
* 생성 요청 시 잘못된 http method를 사용하던 오류 수정 ([8f774f5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/8f774f5a0027428fed313beac07788b74f454d46))


### Features

* add apisix consumer api ([111c8c9](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/111c8c9a17278534f969fab801a38a067eefb6bb))
* add apisix credential api ([57a9ddf](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/57a9ddfb09f88b7fad6ff7a93d3c5d18ef84fd05))
* add apisix route api ([65bdf1a](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/65bdf1a2082638080f663f20392e428927a148af))
* add clearPlugins builder method ([891d1b1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/891d1b1a752aab86f0f2fade2099a72ccb3b64b3))
* add gcloud-subnet-restriction ([559ac45](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/559ac454f9593aae6520ceea6ad108b51edc41d1))
* add ip-restriction plugin ([54fb8d6](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/54fb8d61393dc90ffb71703a8078369f63bc72dd))
* add plugin config api ([b6d8f17](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/b6d8f17587b4c237d04ec00f4ca7ae8f1e0466b9))
* add proxy-rewrite plugin ([986d438](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/986d438b1c501e6fe75c7fb77664b1f6764c604c))
* add response-rewrite plugin ([10b3d6c](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/10b3d6c749c3885b9dc54c9f25512eb5e4bdfcb9))
* add s3gateway ([f7793b1](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/f7793b12b8b92bdc833b7251b7c182d4a6c8ab7c))
* add userurl-auth ([6d9bee6](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/6d9bee65367631237219e6b545882c3cf3439020))
* casbin 플러그인에 anonymous roles 필드 추가 ([5d9d18f](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/5d9d18f51be979fa38bd607bf7bbb8b15e3d0d5e))
* 기본 플러그인 설정 모델 추가 ([842b5b7](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/842b5b766bed98180db2c5ab21d33d992264fcf1))
* 라우트 객체에 vars 필드 추가 ([5838dd5](https://gitlab.gabia.com/cloud/system/common-lib/apisix-java-sdk/commit/5838dd5222785aba16b7b290254bdeb06c329d5e))
