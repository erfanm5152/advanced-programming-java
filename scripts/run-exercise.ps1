param(
    [Parameter(Mandatory)]
    [ValidateSet('custom-linked-list', 'banking-cli', 'stack', 'store-inventory',
                 'card-board-game', 'observer-club-news', 'observer-news-channels')]
    [string]$Exercise
)

$root = Split-Path -Parent $PSScriptRoot
$source = Join-Path (Join-Path $root 'exercises') $Exercise
$output = Join-Path (Join-Path $root 'build') $Exercise
$mainClass = if ($Exercise -eq 'store-inventory') { 'Main' } else { 'Run' }
New-Item -ItemType Directory -Path $output -Force | Out-Null
$javaFiles = (Get-ChildItem -LiteralPath $source -Filter '*.java' -File).FullName
& javac -encoding UTF-8 -d $output @javaFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -cp $output $mainClass
exit $LASTEXITCODE
