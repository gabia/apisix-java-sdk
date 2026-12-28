# Changelog

## [1.1.0](https://github.com/gabia/apisix-java-sdk/compare/1.0.0...1.1.0) (2026-12-28)


### Dependencies

* bump io.github.cdimascio:dotenv-java from 3.2.0 to 3.3.0 ([#23](https://github.com/gabia/apisix-java-sdk/issues/23)) ([df268bc](https://github.com/gabia/apisix-java-sdk/commit/df268bc6bf94aca315b2d90d0878191188faf817))

## 1.0.0 (2026-12-22)


### ⚠ BREAKING CHANGES

* jackson2와 jackson3 분리 지원
* model final 키워드 수정
* 모델 데이터 타입 변경
* 인터페이스 Nullability 변경
* API가 null을 반환함

### Features

* add apisix consumer api ([44edc44](https://github.com/gabia/apisix-java-sdk/commit/44edc442dd67815623a1654e87695bb9b17feb48))
* add apisix credential api ([f59c89b](https://github.com/gabia/apisix-java-sdk/commit/f59c89b47c489a0eb3bbff905c095a1cd597a9ef))
* add apisix route api ([6853542](https://github.com/gabia/apisix-java-sdk/commit/685354204c76aab888165d6aa59f600526e9944d))
* add apisix-gcloud-cloudlog-gateway to bom ([5fc8305](https://github.com/gabia/apisix-java-sdk/commit/5fc830530adc3eb601ff881f11f951f229977dd0))
* add apisix-java-sdk-bom ([2d2516f](https://github.com/gabia/apisix-java-sdk/commit/2d2516fec54d5feeef420e9f3ae75f7db7a97d3d))
* add attach-consumer-label plugin ([a4bd8df](https://github.com/gabia/apisix-java-sdk/commit/a4bd8df18474c5a6243ea7dc86648f620d74b10a))
* add clearPlugins builder method ([ac0b5b4](https://github.com/gabia/apisix-java-sdk/commit/ac0b5b48fe4748822216b733b78b5230ac249536))
* add cloud-s3 plugin configuration ([aa65ac3](https://github.com/gabia/apisix-java-sdk/commit/aa65ac316b8a37eda40f602e9ec44234113c5277))
* add equals and hashcode ([00213e9](https://github.com/gabia/apisix-java-sdk/commit/00213e976816c62f570d8181e2789d695d576215))
* add fault-injection plugin ([c9acb8e](https://github.com/gabia/apisix-java-sdk/commit/c9acb8ef526332acc7b57ba42660c873248fd310))
* add gcloud-changelog plugin metadata configuration ([501e54e](https://github.com/gabia/apisix-java-sdk/commit/501e54ea24cf88fa299e348b13a058134fb1ef69))
* add gcloud-subnet-restriction ([8bcdf6e](https://github.com/gabia/apisix-java-sdk/commit/8bcdf6ef6bcd8182f90ca20ffe19b6e7399df38e))
* add gcloud-tenant-injector ([81f3600](https://github.com/gabia/apisix-java-sdk/commit/81f3600d9b5b20525793830f9776d056425d7e04))
* add global rule api ([70ab624](https://github.com/gabia/apisix-java-sdk/commit/70ab62440c7d82cc9de0aadb5b959844aa1a0ed7))
* add ip-restriction plugin ([11f2cd5](https://github.com/gabia/apisix-java-sdk/commit/11f2cd51e2c4988776837f16d0cc4000d1785933))
* add mmdb-lookup ([2849246](https://github.com/gabia/apisix-java-sdk/commit/284924627ae3c2892fed1fb5abd101d380c269a1))
* add plugin config api ([2ceaa92](https://github.com/gabia/apisix-java-sdk/commit/2ceaa9259264bcd25d03c9b5315d7f1480259f58))
* add plugin metadata api ([0cd098e](https://github.com/gabia/apisix-java-sdk/commit/0cd098ed0152e70cd394e14051442b4e1b85f318))
* add proxy-rewrite plugin ([ee3cf91](https://github.com/gabia/apisix-java-sdk/commit/ee3cf914bc2b510d77bb1a80bb54c8c5aae69210))
* add response-rewrite plugin ([cf0f1a3](https://github.com/gabia/apisix-java-sdk/commit/cf0f1a3b87e00ff1adab746e6f49df81fce14f82))
* add s3-metrics ([9de0781](https://github.com/gabia/apisix-java-sdk/commit/9de0781c27e018d7f1ef368cf103460d69095311))
* add s3gateway ([7de3b18](https://github.com/gabia/apisix-java-sdk/commit/7de3b1832888fac6ab2d56c17cb9b74088cda97a))
* add Spring Boot 3/4 starter modules ([ef33d36](https://github.com/gabia/apisix-java-sdk/commit/ef33d36b71619b564b9d84b96dba24b71c27ff51))
* add timeout ([b3b81e5](https://github.com/gabia/apisix-java-sdk/commit/b3b81e530c6ebda35884e04fdba032dd4ce5f340))
* add userurl-auth ([6f2fd76](https://github.com/gabia/apisix-java-sdk/commit/6f2fd7623b25ae4b55faec4b76b3ce2ac60de0b6))
* apisix-java-sdk-resilience4j 모듈 추가 ([7a9d7ce](https://github.com/gabia/apisix-java-sdk/commit/7a9d7ce62795152473745d71c587a79118eb160d))
* ApisixRequestExecutor에서 HttpClient를 직접 사용하지 않고 Processor를 사용하도록 수정 ([58044aa](https://github.com/gabia/apisix-java-sdk/commit/58044aa89f9517e5bee0e76a47cb444978772725))
* aws-sigv4-auth 플러그인 만료 시각 필드 추가 ([044dbff](https://github.com/gabia/apisix-java-sdk/commit/044dbff21de77c82c12dc09c2bebe9379fc3e1db))
* AwsSigv4AuthPluginConfiguration에 alias 필드 추가 ([bd83545](https://github.com/gabia/apisix-java-sdk/commit/bd835453551fa0bfc6fcb5576626cc837a257fe9))
* casbin 플러그인에 anonymous roles 필드 추가 ([6b1dce3](https://github.com/gabia/apisix-java-sdk/commit/6b1dce35728c83cbbee45ea4e0034342854ce6f1))
* change instant to zoneddatetime ([9b48769](https://github.com/gabia/apisix-java-sdk/commit/9b4876916715220121ceb9418127eabb9aa6490d))
* **cloudlog:** 플러그인 이름 표준화 ([d5a0da3](https://github.com/gabia/apisix-java-sdk/commit/d5a0da3d78fa76adf103d17bd5bc180ce8cb17c6))
* consumer_dispatch 제공하는 gcloud-cloudlog-gateway ([25e2c60](https://github.com/gabia/apisix-java-sdk/commit/25e2c609556a54c37babfe7984865b1b4dfc98c0))
* gabiacloud_consumer_dispatch 플러그인 추가 ([bf2f6da](https://github.com/gabia/apisix-java-sdk/commit/bf2f6da85933015ac11949addd102c968f82b904))
* gcloud-changelog 플러그인 메타데이터 정의 ([5e0b424](https://github.com/gabia/apisix-java-sdk/commit/5e0b424698f03a70655b64de998c6393fbb954e4))
* gcloud-tenant-injector 필드 변경 ([2e55c4c](https://github.com/gabia/apisix-java-sdk/commit/2e55c4ca59e1d8db0980919269a11a9b73f16cd6))
* jackson ([7a60771](https://github.com/gabia/apisix-java-sdk/commit/7a6077176d0a8caddc0987b695d606f65d19ad4a))
* key-auth 플러그인 추가 ([4855ea2](https://github.com/gabia/apisix-java-sdk/commit/4855ea2a11085e902baa0f1c12093d4c6993c802))
* labelable이 NonNull하게 수정 ([5e4fc5a](https://github.com/gabia/apisix-java-sdk/commit/5e4fc5a0c8d8f3819715e128350de7a210967968))
* limit-count 플러그인 추가 ([d22ee61](https://github.com/gabia/apisix-java-sdk/commit/d22ee61a3989c8314035863986912cf2f87564d5))
* migrate github actions ([0ea5b85](https://github.com/gabia/apisix-java-sdk/commit/0ea5b851459c0eefdd17ebbfd6910bfc345f2ba4))
* real-ip 플러그인 추가 ([f732ddd](https://github.com/gabia/apisix-java-sdk/commit/f732ddd74600f96e5f330712c1343ade842a711d))
* remove cloudlog ([a758b4b](https://github.com/gabia/apisix-java-sdk/commit/a758b4b8e3cb9cd34b8687597c1b51f655e64885))
* remove final ([c8329ef](https://github.com/gabia/apisix-java-sdk/commit/c8329ef6da6a5ce7e5fe7fcc9019c42bc495ef81))
* remove s3gateway sdk ([a1f109f](https://github.com/gabia/apisix-java-sdk/commit/a1f109f62f37646933bfcbc2f5b659c7d50cc898))
* s3 metrics logger ([0331e61](https://github.com/gabia/apisix-java-sdk/commit/0331e6100edf2c5872ccce3108960daedfc82fd3))
* 기본 플러그인 설정 모델 추가 ([7d063f3](https://github.com/gabia/apisix-java-sdk/commit/7d063f32bea8ab144d3ed0833a205a104ea119cc))
* 라우트 객체에 vars 필드 추가 ([98d8c54](https://github.com/gabia/apisix-java-sdk/commit/98d8c5440efc839ac9af35df85f7f9ed824d4e0c))
* 엔티티가 없는 경우 null을 반환하도록 수정 ([ff78411](https://github.com/gabia/apisix-java-sdk/commit/ff7841195e4ab17bd100b6c12df814e8283a219b))


### Bug Fixes

* add json include non empty ([64efca2](https://github.com/gabia/apisix-java-sdk/commit/64efca20ae40aace564c08987dbc773a65adc3a5))
* add missing labels field ([d206f75](https://github.com/gabia/apisix-java-sdk/commit/d206f75da5829d65f1977532cf272b2642e56595))
* apisix에서 roles가 빈 오브젝트 형식으로 들어오는 경우도 역직렬화할 수 있도록 수정 ([8b93b70](https://github.com/gabia/apisix-java-sdk/commit/8b93b7047687663010adf348f011f89e861fb87c))
* AwsSigv4AuthPluginConfiguration 필드를 nullable로 수정 ([ee4f9ae](https://github.com/gabia/apisix-java-sdk/commit/ee4f9ae0fda2140eb14c07c9242931c77cad4d93))
* change jackson dependency ([a6b8db0](https://github.com/gabia/apisix-java-sdk/commit/a6b8db042759d53e07294cea0811b574a8b975cf))
* collection 필드의 값이 존재하지 않을 경우 빈 collection으로 초기화되도록 수정 ([18c2506](https://github.com/gabia/apisix-java-sdk/commit/18c2506ad1ad5b6c4a22d616e8e145c8b1551a8c))
* CORS allow_headers 직렬화 시 빈 문자열 유지 ([e574326](https://github.com/gabia/apisix-java-sdk/commit/e574326138a6993d1b7b31618ceabd15d22e6144))
* credential data model ([0be680a](https://github.com/gabia/apisix-java-sdk/commit/0be680aacba754b4ae5d898d0f8c22bdf964f2d6))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.19.2 ([323876c](https://github.com/gabia/apisix-java-sdk/commit/323876cac1ab17f7d88e6f31036459a83a4f9afa))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.20.0 ([d8d55ab](https://github.com/gabia/apisix-java-sdk/commit/d8d55ab333977f3577e72bd672527236b312af59))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.20.1 ([592a4b5](https://github.com/gabia/apisix-java-sdk/commit/592a4b5167b0d52da07995074a001fcf176c4b38))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.0 ([93d9c5c](https://github.com/gabia/apisix-java-sdk/commit/93d9c5cc19c3a2573857dab3693751e617f08906))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.1 ([f95c683](https://github.com/gabia/apisix-java-sdk/commit/f95c683f7180e32e15a13368336badbe1fa6eda0))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.2 ([f5ec658](https://github.com/gabia/apisix-java-sdk/commit/f5ec6581f9dc3a720812c5d26cd17e6e7c30eead))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.21.3 ([d87a56b](https://github.com/gabia/apisix-java-sdk/commit/d87a56b709a02bcb9b4d7da3e2fe064e078967d4))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.0 ([fcf08d3](https://github.com/gabia/apisix-java-sdk/commit/fcf08d300f13b546867c458e584d3a01ac4bc333))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.1 ([ec32626](https://github.com/gabia/apisix-java-sdk/commit/ec326269fab16563c33029b18a06e44b4f30ead4))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.2 ([8970231](https://github.com/gabia/apisix-java-sdk/commit/89702315d51c00efde192f0cd3f66a53e5b2636d))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.22.3 ([d11072f](https://github.com/gabia/apisix-java-sdk/commit/d11072fc9d0f03e3fac72dd51dac2530352c5ee6))
* **deps:** update dependency com.fasterxml.jackson:jackson-bom to v2.23.1 ([44188ce](https://github.com/gabia/apisix-java-sdk/commit/44188ce4d79db66b80043a1e3b4c69aa53f06096))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v2 ([fc600ce](https://github.com/gabia/apisix-java-sdk/commit/fc600cef0b72e2139a71770b780ae4e26f867801))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3 ([57cd8ae](https://github.com/gabia/apisix-java-sdk/commit/57cd8ae0b851500e7482086c3f8d04c4f216249a))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3.3.0 ([fbe3789](https://github.com/gabia/apisix-java-sdk/commit/fbe3789ed7d1c07eb28f32ed445869c2595970f9))
* **deps:** update dependency com.gabia.cloud.gradle:gcloud-conventions to v3.4.0 ([6931c89](https://github.com/gabia/apisix-java-sdk/commit/6931c89cb79e32ad67b914aa7136200bf86ba322))
* **deps:** update dependency com.gabia.cloud.pmd:gcloud-pmd-rulesets to v2.6.0 ([c3c5320](https://github.com/gabia/apisix-java-sdk/commit/c3c5320e969c87b9e963f0572573e6be0a3852b1))
* **deps:** update dependency com.gabia.cloud.pmd:gcloud-pmd-rulesets to v2.7.0 ([9f24797](https://github.com/gabia/apisix-java-sdk/commit/9f247971838bf5c5f06c7c3139220150fc2b5fb8))
* **deps:** update dependency io.github.resilience4j:resilience4j-retry to v2.4.0 ([8afbcac](https://github.com/gabia/apisix-java-sdk/commit/8afbcacae1fbca84d11cf68c194ddaf74c8a10cb))
* **deps:** update dependency org.jspecify:jspecify to v1.0.1 ([ce16c0e](https://github.com/gabia/apisix-java-sdk/commit/ce16c0e96f56f197dbaf2c896799e165f1d39303))
* **deps:** update dependency org.junit:junit-bom to v5.13.3 ([455d2c8](https://github.com/gabia/apisix-java-sdk/commit/455d2c8baa8c5a92e5cc7d85d9a2ea463ba82cac))
* **deps:** update dependency org.junit:junit-bom to v5.13.4 ([86374e5](https://github.com/gabia/apisix-java-sdk/commit/86374e5acbc37eff4848d548fe52e43b0159f5ec))
* **deps:** update dependency org.mockito:mockito-bom to v5.21.0 ([39d778f](https://github.com/gabia/apisix-java-sdk/commit/39d778f1d25dc23c18ccfaccce2dae257330e1d2))
* **deps:** update dependency org.mockito:mockito-bom to v5.22.0 ([8632901](https://github.com/gabia/apisix-java-sdk/commit/8632901ee27c84c29350f43c79f4385af58c4c3e))
* **deps:** update dependency org.mockito:mockito-bom to v5.23.0 ([6ae9cca](https://github.com/gabia/apisix-java-sdk/commit/6ae9ccaf8b4b5133d281c316358b88c0ef03c618))
* **deps:** update dependency org.mockito:mockito-bom to v5.24.0 ([ce0f499](https://github.com/gabia/apisix-java-sdk/commit/ce0f499f8bbe0baacfac1f6f0cff2d970a2091f5))
* **deps:** update dependency org.mockito:mockito-bom to v5.25.0 ([8df77ff](https://github.com/gabia/apisix-java-sdk/commit/8df77ff2da8acdf4b694cd9ad257cf11ee1530d2))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.18 ([41bdd9a](https://github.com/gabia/apisix-java-sdk/commit/41bdd9aac82598860dcd863546fdc94d2206e09c))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.19 ([ae1e03f](https://github.com/gabia/apisix-java-sdk/commit/ae1e03f1f28230716a832fc4e8adcfd670679471))
* **deps:** update dependency org.slf4j:slf4j-bom to v2.0.20 ([a0a89e3](https://github.com/gabia/apisix-java-sdk/commit/a0a89e3c101485a203a9940c91bb0fcfd048f2c8))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v1.21.3 ([8f2845c](https://github.com/gabia/apisix-java-sdk/commit/8f2845c1834e931f29b69d0a59a3e3884b4c2225))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v1.21.4 ([647b09f](https://github.com/gabia/apisix-java-sdk/commit/647b09fc65be6bcbaef111b27c00ad5d0f228157))
* **deps:** update dependency org.testcontainers:testcontainers-bom to v2 ([90b20e2](https://github.com/gabia/apisix-java-sdk/commit/90b20e263a95d36a1f69fd5b85e53b3c6a5bbbc6))
* **deps:** update dependency tools.jackson:jackson-bom to v3.2.4 ([8f2e428](https://github.com/gabia/apisix-java-sdk/commit/8f2e428aa6c7373307914682a426fb24a3fb0556))
* **deps:** update dependency tools.jackson:jackson-bom to v3.3.1 ([4e75a6b](https://github.com/gabia/apisix-java-sdk/commit/4e75a6b4f969b714243dd9001ae7a1ad794547fb))
* **deps:** update jackson monorepo ([be49e68](https://github.com/gabia/apisix-java-sdk/commit/be49e68f5d8d8b505905d98a5a84edca9b57e12f))
* **deps:** update jackson monorepo ([de4c01c](https://github.com/gabia/apisix-java-sdk/commit/de4c01c2b9f41d53b6e9d7c4eae7da49f9e143b0))
* **deps:** update spring boot ([b4caeba](https://github.com/gabia/apisix-java-sdk/commit/b4caebab84daf6ba783cefed50283f99df909771))
* **deps:** Upgrade junit to 6.0.0 ([78d1d14](https://github.com/gabia/apisix-java-sdk/commit/78d1d1483953766a70d3b6871815d7d93b68b174))
* exclude release-please manifest from prettier ([715c812](https://github.com/gabia/apisix-java-sdk/commit/715c8126a9a1a55b2a4f1ba9707f5d11275335d7))
* expose jackson-annotations as api ([4345231](https://github.com/gabia/apisix-java-sdk/commit/434523195bea2af25205b0e9207a92798487e20a))
* request body plugins 필드가 비었을 때 직렬화 가능하도록 수정 ([4205599](https://github.com/gabia/apisix-java-sdk/commit/4205599dd2da8060b532a05cf966064c55996c92))
* retry config builder 제네릭 수정 ([6bab011](https://github.com/gabia/apisix-java-sdk/commit/6bab011a23c012f82bc40fb792ef82a12c1a76fa))
* route parameter 수정 ([76c371b](https://github.com/gabia/apisix-java-sdk/commit/76c371b9369ed7fd56c58dc17faf97c394359bb6))
* RouteRequest의 from 메서드를 static으로 수정 ([7a8e9b9](https://github.com/gabia/apisix-java-sdk/commit/7a8e9b9c0d12dfb417cfbd71a7fd0753f4aa87f8))
* typo ip-restriction plugin name ([9c37bef](https://github.com/gabia/apisix-java-sdk/commit/9c37befee5461757fc5c34034e30521ec3e159e8))
* upstream api 잘못된 uri 수정 ([9902858](https://github.com/gabia/apisix-java-sdk/commit/99028580ac76daffb759fa4cb8d67efd1bf40911))
* 빈 응답 값을 파싱하다 오류나는 문제 수정 ([6311a90](https://github.com/gabia/apisix-java-sdk/commit/6311a908b5270254184c80460ac5354f73aee296))
* 생성 요청 시 잘못된 http method를 사용하던 오류 수정 ([334ca2c](https://github.com/gabia/apisix-java-sdk/commit/334ca2c490cb6244b8d2ccc8805545965d5230b4))
* 식별자로 Admin API 경로를 벗어나 다른 자원·호스트로 요청이 전송되는 문제 수정 ([a03201f](https://github.com/gabia/apisix-java-sdk/commit/a03201f70f8b42391ef8b591ecd2bbe070b3c516)), refs [#2](https://github.com/gabia/apisix-java-sdk/issues/2)
* 조회한 Route · Upstream 을 다시 적용하면 미지정 값이 primitive 기본값으로 저장되는 문제 수정 ([5e40c17](https://github.com/gabia/apisix-java-sdk/commit/5e40c17340893c1993d886fd372c207f20ff5d7e))
* 필드가 없는 PluginConfiguration도 직렬화되도록 설정 ([cc0dd06](https://github.com/gabia/apisix-java-sdk/commit/cc0dd06aebc8289cca4bb5635df88640c17e7bc8))


### Dependencies

* bump com.diffplug.spotless:com.diffplug.spotless.gradle.plugin from 8.10.4 to 8.12.0 ([#12](https://github.com/gabia/apisix-java-sdk/issues/12)) ([fdc1425](https://github.com/gabia/apisix-java-sdk/commit/fdc1425bd02d150ca004fdbecdbf01f0a77b6ab6))
* bump io.freefair.gradle:lombok-plugin from 9.8.2 to 9.8.3 ([#11](https://github.com/gabia/apisix-java-sdk/issues/11)) ([c85f35f](https://github.com/gabia/apisix-java-sdk/commit/c85f35f15d3d77c7f6a8d9a85088e02ab8afcaf7))
* bump Spring Boot 4 dependencies from 4.1.2 to 4.2.0 ([#13](https://github.com/gabia/apisix-java-sdk/issues/13)) ([3a45802](https://github.com/gabia/apisix-java-sdk/commit/3a45802bf68a9a3f3b091676368d175198ff2d8d))


### Miscellaneous Chores

* migrate to com.gabiacloud and prepare 1.0.0 release ([5b04605](https://github.com/gabia/apisix-java-sdk/commit/5b0460524759ef747378465ddef6554bbbf11aca))
