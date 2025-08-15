# **TGbot_for_removing_from_channel**

**Project:** telegram bot to provide an opportunity to conveniently exclude a user from the list of private channels

**Admin** - the role for excluding a user from the list of private channels

## **Requirements**
Java 11+\
Telegram\
Maven\
PostrgeSQL\
Liquibase\
SLF4J + Logback\
Token bot (@BotFather) (https://t.me/BotFather)

## **Main features** 
Manually excluding a user from private channels

### **Install**
- Clone this repository to your local PC\
`git clone https://github.com/Evgeny-trdv/TGbot_for_removing_users.git`
or Download this repository as zip and unzip\
- Go to TGbot_for_working_with_user folder. In terminal , type the following commands\
`mvn clean package`\
After compiled successfully, you will get the fat jar with name\
`java -jar target/DeletingBotApplication.jar`
