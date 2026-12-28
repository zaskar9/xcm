# eXtensible Content Management
XCM (formerly known as CMServer) is a web content management system developed by the Global Information Systems (GlobIS) group at ETH Zurich from 2000 to 2007.

CMServer was created as part of the diploma thesis of Michael Grossniklaus. It is an object-oriented framework that separates the content, structure, and layout of a website. Texts, pictures, links, and pages are stored as objects in a database based on OMS Java, the group's object-oriented data management framework. To deliver a page, a Java servlet generates an XML document from these objects, assembles a matching XSLT stylesheet from templates, and applies one to the other. The same content can therefore be presented in several markup languages, such as HTML for web browsers and WML for mobile phones. The system also supports multilingual content, workflow states, and user-defined component types.

> Michael Grossniklaus: *CMServer – An Object-Oriented Framework for Website Development and Content Management*. Diploma thesis, ETH Zurich, 2001. [https://doi.org/10.3929/ethz-a-004916852](https://doi.org/10.3929/ethz-a-004916852)

## Requirements
- **JDK 8** to compile and run XCM. The source code is Java 1.4, which newer JDKs no longer compile. On macOS, Azul Zulu 8 can be installed with `brew install --cask zulu@8`.
- **Apache Maven 3.6.3** or later. Maven itself can run on a newer JDK.
- **Internet access** for the first build. Maven downloads its plugins and most libraries, and the first start downloads Apache Tomcat 4.1.18. The libraries `sigtec.jar` and `xdatabase.jar` are not available from Maven Central and are included in `lib`.

## Compile
```bash
mvn package
```
This creates the web application `target/cmserver.war`. Maven looks for an installed JDK 8 in the usual places by itself. The warnings about `systemPath` and about the obsolete source and target value 1.4 are expected.

## Run
```bash
mvn package cargo:run
```
This builds XCM and starts it on Tomcat, which accepts connections from the local machine only. Tomcat's JDK 8 is set by `xcm.jdk.home` in `pom.xml`, which points to Zulu 8 on macOS. If your JDK 8 is somewhere else, pass its location:
```bash
mvn package cargo:run -Dxcm.jdk.home=/path/to/jdk8
```
Once Maven reports that Tomcat has started on port 8080, open one of these pages. XML parse errors about `cargocpc` during the start can be ignored.

- Example website: <http://localhost:8080/cmserver/engines/builder?page=>
- The same page in edit mode: <http://localhost:8080/cmserver/engines/builder?page=&edit=true>

Changes made in edit mode are lost the next time XCM is started with this command. Press Ctrl-C to stop the server.

To use another port, change both `xcm.port` in `pom.xml` and `cmserver.server.serverport` in `webapp/conf/server.properties`.
