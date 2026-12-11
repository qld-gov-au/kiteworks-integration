## Kiteworks integration

This library is a swagger generated item that connects to a kiteworks private server.
It is made in two parts, a native java 21 client and a spring-boot wrapper when required to
DI wire into a spring boot application.

### Integration Testing

Due to needing a real endpoint to test against and [QGEA policy: Digital service standard - Make source code open by default](https://www.forgov.qld.gov.au/information-and-communication-technology/qgea-policies-standards-and-guidelines/digital-service-standard).
The credentials to a live Kiteworks endpoint can't be provided. They are set in GitHub actions secrets in this repo 
and if tests are run without them will skip the Integration tests suite.

**The system is designed to skip Integration Testing if secrets are not available.**


#### How to run locally
Please look up 1password for test secrets in note "kiteworks-integration"

example command for secretes required for integration testing:
```bash
export SERVER=""
export KITEWORKS_ACTIVITY_LIST_UUID=""
export KITEWORKS_ACTIVITY_LIST2_UUID=""
export KITEWORKS_USER_AGENT="my-user-agent"
export KITEWORKS_ACCESS_TOKEN_URI="https://${SERVER}/oauth/token"
export KITEWORKS_BASE_URI="https://${SERVER}/"
export KITEWORKS_ISSUER_URI="https://${APP_DOMAIN}/"
export KITEWORKS_CLIENT_APP_SCOPES='*/*/*'
export KITEWORKS_CLIENT_SECRET=''
export KITEWORKS_CLIENT_ID=""
export KITEWORKS_USERNAME="user@email"
export KITEWORKS_PRIVATE_KEY=""
export KITEWORKS_AUDIENCE_URI="https://${SERVER}"

mvn verify
```

IntelliJ environment args are without double quotes and split by ;
i.e.
```
KITEWORKS_CLIENT_APP_SCOPES=*/*/*;ETC
```


### How to release a new version

See [DEPLOYMENT.md](DEPLOYMENT.md)
