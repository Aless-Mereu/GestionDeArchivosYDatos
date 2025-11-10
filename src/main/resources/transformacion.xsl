<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes" encoding="UTF-8"/>

    <xsl:template match="/">
        <html>
            <head>
                <title>Lista de Usuarios</title>
                <style>
                    body {
                    font-family: Arial, sans-serif;
                    margin: 20px;
                    background-color: #f5f5f5;
                    }
                    h1 {
                    color: #333;
                    text-align: center;
                    }
                    .usuario-card {
                    background-color: white;
                    border-radius: 8px;
                    padding: 15px;
                    margin: 15px 0;
                    box-shadow: 0 2px 4px rgba(0,0,0,0.1);
                    }
                    .usuario-card h3 {
                    color: #2c3e50;
                    margin-top: 0;
                    }
                    .info-item {
                    margin: 8px 0;
                    padding: 5px 0;
                    }
                    .label {
                    font-weight: bold;
                    color: #555;
                    }
                    .value {
                    color: #333;
                    }
                    .contador {
                    text-align: center;
                    color: #666;
                    margin: 20px 0;
                    }
                </style>
            </head>
            <body>
                <h1>📋 Lista de Usuarios</h1>
                <div class="contador">
                    <p>Total de usuarios: <strong><xsl:value-of select="count(//usuario)"/></strong></p>
                </div>

                <xsl:for-each select="//usuario">
                    <div class="usuario-card">
                        <h3>👤 <xsl:value-of select="nombre"/></h3>
                        <div class="info-item">
                            <span class="label">📧 Email:</span>
                            <span class="value"><xsl:value-of select="mail"/></span>
                        </div>
                        <div class="info-item">
                            <span class="label">📱 Teléfono:</span>
                            <span class="value"><xsl:value-of select="telefono"/></span>
                        </div>
                        <div class="info-item">
                            <span class="label">🏷️ ID Perfil:</span>
                            <span class="value"><xsl:value-of select="idPerfil"/></span>
                        </div>
                    </div>
                </xsl:for-each>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>