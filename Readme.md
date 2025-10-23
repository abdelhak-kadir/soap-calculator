# SOAP Calculator Service

A simple JAX-WS SOAP web service that provides basic calculator operations.

## 📋 Prerequisites

- **Java JDK 11** or higher
- **Maven 3.6+**
- **curl** (for testing)

## 🚀 Getting Started

### 1. Build the Project

```bash
mvn clean compile
```

### 2. Run the SOAP Server

```bash
mvn exec:java -Dexec.mainClass="com.example.jaxws.SoapServer"
```

Or compile and run directly:

```bash
mvn clean package
java -cp target/classes com.example.jaxws.SoapServer
```

You should see:
```
✅ Service SOAP démarré sur : http://localhost:8081/calculatrice
📄 WSDL disponible à : http://localhost:8081/calculatrice?wsdl
```

### 3. Verify the Service is Running

Open your browser or use curl to view the WSDL:

```bash
curl http://localhost:8081/calculatrice?wsdl
```

## 🧪 Testing with curl

### Linux / macOS / Git Bash (Windows)

#### Test Addition Operation

```bash
curl -X POST http://localhost:8081/calculatrice \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d '<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:jax="http://jaxws.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <jax:add>
         <a>15</a>
         <b>25</b>
      </jax:add>
   </soapenv:Body>
</soapenv:Envelope>'
```

**Expected Response:**
```xml
<?xml version="1.0" ?>
<S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
    <S:Body>
        <ns2:addResponse xmlns:ns2="http://jaxws.example.com/">
            <return>40</return>
        </ns2:addResponse>
    </S:Body>
</S:Envelope>
```

### Windows (Command Prompt)

```cmd
curl -X POST http://localhost:8081/calculatrice ^
  -H "Content-Type: text/xml; charset=utf-8" ^
  -H "SOAPAction: \"\"" ^
  -d "<?xml version=\"1.0\" encoding=\"UTF-8\"?><soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:jax=\"http://jaxws.example.com/\"><soapenv:Header/><soapenv:Body><jax:add><a>15</a><b>25</b></jax:add></soapenv:Body></soapenv:Envelope>"
```

### Windows (PowerShell)

```powershell
$body = @'
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:jax="http://jaxws.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <jax:add>
         <a>15</a>
         <b>25</b>
      </jax:add>
   </soapenv:Body>
</soapenv:Envelope>
'@

Invoke-WebRequest -Uri "http://localhost:8081/calculatrice" `
  -Method POST `
  -ContentType "text/xml; charset=utf-8" `
  -Headers @{"SOAPAction"='""'} `
  -Body $body
```

## 📝 SOAP Request Format

The SOAP request structure for the `add` operation:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:jax="http://jaxws.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <jax:add>
         <a>NUMBER1</a>
         <b>NUMBER2</b>
      </jax:add>
   </soapenv:Body>
</soapenv:Envelope>
```

Replace `NUMBER1` and `NUMBER2` with your desired integers.

## 🧪 Additional Test Examples

### Test with Different Numbers

**Linux/macOS:**
```bash
# Test: 100 + 200 = 300
curl -X POST http://localhost:8081/calculatrice \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d '<?xml version="1.0"?><soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:jax="http://jaxws.example.com/"><soapenv:Body><jax:add><a>100</a><b>200</b></jax:add></soapenv:Body></soapenv:Envelope>'
```

**Windows CMD:**
```cmd
curl -X POST http://localhost:8081/calculatrice ^
  -H "Content-Type: text/xml; charset=utf-8" ^
  -H "SOAPAction: \"\"" ^
  -d "<?xml version=\"1.0\"?><soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:jax=\"http://jaxws.example.com/\"><soapenv:Body><jax:add><a>100</a><b>200</b></jax:add></soapenv:Body></soapenv:Envelope>"
```

### Test with Negative Numbers

```bash
# Test: -50 + 30 = -20
curl -X POST http://localhost:8081/calculatrice \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d '<?xml version="1.0"?><soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:jax="http://jaxws.example.com/"><soapenv:Body><jax:add><a>-50</a><b>30</b></jax:add></soapenv:Body></soapenv:Envelope>'
```

## 🛠️ Using SOAP Request Files

For easier testing, you can save the SOAP request to a file:

**request.xml:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:jax="http://jaxws.example.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <jax:add>
         <a>42</a>
         <b>58</b>
      </jax:add>
   </soapenv:Body>
</soapenv:Envelope>
```

**Linux/macOS:**
```bash
curl -X POST http://localhost:8081/calculatrice \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d @request.xml
```

**Windows CMD:**
```cmd
curl -X POST http://localhost:8081/calculatrice ^
  -H "Content-Type: text/xml; charset=utf-8" ^
  -H "SOAPAction: \"\"" ^
  -d @request.xml
```

## 🔍 Troubleshooting

### Port Already in Use
If port 8081 is already in use, modify `SoapServer.java`:
```java
String url = "http://localhost:9090/calculatrice";
```

### Service Not Responding
1. Check if the server is running
2. Verify firewall settings
3. Ensure Java and Maven are properly installed

### Check Server Logs
The server will print received parameters in the console:
```
ADDITION - Paramètres reçus: a=15, b=25
Résultat: 40
```

## 📚 Project Structure

```
soap-calculator/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── jaxws/
│                       ├── CalculatriceService.java
│                       └── SoapServer.java
└── README.md
```

## 🎯 Available Operations

Currently implemented operations:

- **add(a, b)**: Adds two integers and returns the result

## 📖 Additional Resources

- [JAX-WS Documentation](https://javaee.github.io/metro-jax-ws/)
- [SOAP Protocol Specification](https://www.w3.org/TR/soap/)
- [curl Documentation](https://curl.se/docs/)

## 📄 License

This is a sample project for educational purposes.