import re, sys, io

p = r"E:/360MoveData/Users/Administrator/Documents/PeriodicTable/app/src/main/java/rj/periodictable/data/Elements.kt"
with open(p, "r", encoding="utf-8") as f:
    lines = f.readlines()

props = ("electronegativity", "density", "meltingPoint", "boilingPoint")
pat = re.compile(r"^(\s*(?:" + "|".join(props) + r")\s*=\s*)(-?\d+)(\s*,.*)$")
changed = 0
samples = []
for i, ln in enumerate(lines, 1):
    m = pat.match(ln)
    if m:
        new = m.group(1) + m.group(2) + ".0" + m.group(3) + "\n" if not ln.endswith("\n") else m.group(1) + m.group(2) + ".0" + m.group(3) + "\n"
        # preserve newline exactly
        nl = "\n" if ln.endswith("\n") else ""
        new = m.group(1) + m.group(2) + ".0" + m.group(3) + nl
        lines[i-1] = new
        changed += 1
        if len(samples) < 6:
            samples.append((i, ln.rstrip("\n"), new.rstrip("\n")))

with open(p, "w", encoding="utf-8", newline="") as f:
    f.writelines(lines)

print("changed lines:", changed)
for s in samples:
    print(s[0], "|", s[1], " => ", s[2])
