from pathlib import Path
import urllib.request,hashlib
p=Path('lights.jar')
b=p.read_bytes() if p.exists() else urllib.request.urlopen('https://cdn.modrinth.com/data/yBW8D80W/versions/MuAYXyhm/lambdynamiclights-3.1.4%2B1.21.1.jar').read()
if hashlib.sha256(b).hexdigest()!='c91de6935c866c85a68f96ac051dabae6a23b402e345b7141b6fb3c39998612b':raise RuntimeError('Unexpected LambDynamicLights artifact')
if not p.exists():p.write_bytes(b)
