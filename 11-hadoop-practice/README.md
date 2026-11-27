# Hadoop 실습 소스 보관

2026-11-27 로컬 bigdata 폴더에서 확인한 학습 자료입니다. 개인 창작·실행 성공을 뜻하지 않으며, 실습 코드의 작성 주체와 원래 강의자료 출처는 별도 확인이 필요합니다.

- 16_analysis: 최고 기온 Driver, Mapper, Reducer, Combiner 예제
- 2_3_fileSystem ~ 2_5_filesystem: HDFS 읽기·쓰기, 복사, 파일 상태, glob
- 3_1_filesystem ~ 3_3_filesystem: 압축 코덱, SequenceFile
- 4_2_filesystem: WordCount 예제
- 루트: 보조 Java·셸 스크립트

이전에 Jwork의 빈 FindMaxTemp.java만 확인했던 기록과 달리, 여기에는 실제 Mapper·Reducer 연결 코드가 존재합니다. Hadoop 2.x 스타일 API와 JUnit 참조가 섞여 있습니다. 빌드 설정, 대용량 기상 원본, .class/.jar 및 실행 출력은 포함하지 않았으며 이번에 실행하지 않았습니다. 필요한 Hadoop/JUnit 의존성 및 각 파일의 입력·출력 경로를 맞춰 실습해야 합니다.
