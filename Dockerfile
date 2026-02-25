FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY . /app/

RUN apk add --no-cache bash

RUN javac Calculator.java

ENTRYPOINT [ "java" ]

CMD [ "Calculator" ]

