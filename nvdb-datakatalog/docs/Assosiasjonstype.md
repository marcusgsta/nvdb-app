

# Assosiasjonstype


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** |  |  |
|**navn** | **String** |  |  [optional] |
|**egenskapstype** | **String** |  |  |
|**maksimaltAntallVerdier** | **Integer** |  |  [optional] |
|**minimaltAntallVerdier** | **Integer** |  |  [optional] |
|**innhold** | [**AssosiasjonstypeListeInnhold**](AssosiasjonstypeListeInnhold.md) |  |  [optional] |
|**type** | [**AssosiasjonstypeVegobjekttype**](AssosiasjonstypeVegobjekttype.md) |  |  [optional] |
|**innenforMor** | [**InnenforMorEnum**](#InnenforMorEnum) |  |  [optional] |
|**relasjonstype** | [**RelasjonstypeEnum**](#RelasjonstypeEnum) |  |  [optional] |



## Enum: InnenforMorEnum

| Name | Value |
|---- | -----|
| NEI | &quot;NEI&quot; |
| JA | &quot;JA&quot; |
| MED_AVVIK | &quot;MED_AVVIK&quot; |



## Enum: RelasjonstypeEnum

| Name | Value |
|---- | -----|
| ASSOSIASJON | &quot;ASSOSIASJON&quot; |
| AGGREGERING | &quot;AGGREGERING&quot; |
| KOMPOSISJON | &quot;KOMPOSISJON&quot; |
| TOPOLOGI | &quot;TOPOLOGI&quot; |



