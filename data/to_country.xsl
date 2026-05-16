<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="xml" indent="yes" encoding="UTF-8"/>

    <!-- Начало обработки: создаём корневой элемент countries -->
    <xsl:template match="/">
        <countries>
            <xsl:for-each select="//origin[not(. = preceding::origin)]">
                <xsl:sort select="."/>
                <country name="{.}">
                    <xsl:for-each select="//tool[origin = current()]">
                        <tool>
                            <model><xsl:value-of select="model"/></model>
                            <handy><xsl:value-of select="handy"/></handy>
                            <tc>
                                <powerConsumption><xsl:value-of select="tc/powerConsumption"/></powerConsumption>
                                <performance><xsl:value-of select="tc/performance"/></performance>
                                <battery><xsl:value-of select="tc/battery"/></battery>
                            </tc>
                            <material><xsl:value-of select="material"/></material>
                        </tool>
                    </xsl:for-each>
                </country>
            </xsl:for-each>
        </countries>
    </xsl:template>
</xsl:stylesheet>