param(
    [int]$Cantidad = 3,
    [decimal]$Precio = 4,
    [string]$Url = 'http://localhost:8080/api/request'
)

$ErrorActionPreference = 'Stop'
$body = @{ cantidad = $Cantidad; precio = $Precio } | ConvertTo-Json
$respuesta = Invoke-RestMethod -Uri $Url -Method Post -ContentType 'application/json' -Body $body
$esperado = $Cantidad * $Precio
if ($null -eq $respuesta.subtotal -or [decimal]$respuesta.subtotal -ne $esperado) {
    throw "Subtotal incorrecto: esperado $esperado, recibido $($respuesta.subtotal)"
}
$respuesta | ConvertTo-Json -Compress
