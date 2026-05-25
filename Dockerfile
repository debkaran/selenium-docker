FROM bellsoft/liberica-openjdk-alpine:17.0.19-11
# workspace
WORKDIR /home/selenium-docker
# Add the required files
Add target/docker-resources ./
#Run the tests

ENTRYPOINT ["sh", "-c", "java -cp 'libs/*' -Dselenium.grid.enabled=true -Dselenium.grid.hubHost=${HUB_HOST} -Dbrowser=${BROWSER} org.testng.TestNG -threadcount ${THREAD_COUNT} test-suites/${TEST_SUITE}"]