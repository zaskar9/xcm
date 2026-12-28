# About this folder

Apart from standard libraries such as JDOM (b8), Xalan (2.4.0), and the Java Servlet API (2.3),
which are managed by Maven, CMServer also requires two additional libraries that can be found
in this folder.

## OMS Java

[OMS Java](https://doi.org/10.1007/978-1-4471-0719-4_5) (`xdatabase.jar`) is an object-oriented data 
management framework developed by Adrian Kobler during his PhD in the Global Information Systems Group 
at ETH Zurich. It is based on the [OM object data model](https://doi.org/10.1007/BFb0024382), which
combines features of entity-relationship and object-oriented models. CMServer uses it to store the
content, structure, and templates of a website.

## SigTec

SigTec (`sigtec.jar`) is a library of utilities developed by [Beat Signer](https://beatsigner.com)
during his time as a PhD student in the same group. CMServer uses it for logging, MIME types, and 
browser detection.