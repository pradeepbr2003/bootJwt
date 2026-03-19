## Enable Channel Security
Go to src/main/resources path and generate a self-signed certificate using the following command:

```bash
keytool -genkeypair  -alias bootJwt  -keyalg RSA  -keysize 2048  -storetype PKCS12 -keystore keystore.p12  -validity 3650
```

Then, add the following properties to your application.properties file:

```properties
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=bootJwt
server.ssl.key-store-type=PKCS12
server.ssl.key-alias=bootJwt
```
