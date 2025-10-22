##FROM openjdk:8-jre
##
##RUN apt-get update && \
##    apt-get install -y wget tar && \
##    wget https://archive.apache.org/dist/flume/1.9.0/apache-flume-1.9.0-bin.tar.gz && \
##    tar -xvzf apache-flume-1.9.0-bin.tar.gz && \
##    mv apache-flume-1.9.0-bin /opt/flume && \
##    rm apache-flume-1.9.0-bin.tar.gz
##
##ENV FLUME_CONF_DIR=/config
##ENV PATH=$PATH:/opt/flume/bin
##
##EXPOSE 41414
##
##CMD ["flume-ng", "agent", "--conf", "/config", "--conf-file", "/config/flume.conf", "--name", "agent", "-Dflume.root.logger=INFO,console"]
#FROM flume:1.9.0
#
## Copier les fichiers de configuration
#COPY flume/conf/flume.conf /config/flume.conf
#COPY flume/conf/log4j.properties /config/log4j.properties
#
## Optionnel : copier les JARs Hadoop si nécessaire
## COPY hadoop-*.jar /usr/local/apache-flume/lib/
#EXPOSE 41414
#
#CMD ["flume-ng", "agent", "--conf", "/config", "--conf-file", "/config/flume.conf", "--name", "agent", "-Dflume.root.logger=INFO,console"]
FROM bde2020/flume

COPY /conf/flume.conf /config/flume.conf
COPY /conf/log4j.properties /config/log4j.properties
COPY hadoop-lib/ /usr/local/apache-flume/apache-flume-1.7.0-SNAPSHOT-bin/lib/



EXPOSE 41414
#FROM bitnami/flume:1.11.0
#
#COPY /conf/flume.conf /config/flume.conf
#COPY /conf/log4j.properties /config/log4j.properties
#
#EXPOSE 41414
#CMD ["flume-ng", "agent", "--conf", "/config", "--conf-file", "/config/flume.conf", "--name", "agent", "-Dflume.root.logger=INFO,console"]

