# Gatekeeper Sim

Prosta, tekstowa symulacja pracy strażnika granicznego.

## Zasady
- Gra trwa 7 dni.
- Każdego dnia sprawdzasz 3-5 odwiedzających.
- Podejmujesz decyzję:
  - `A` = akceptuj
  - `O` = odrzuć
- Złe decyzje obniżają reputację i budżet, a zwiększają stres.
- Przegrywasz, jeśli:
  - reputacja spadnie do 0,
  - budżet spadnie do 0,
  - stres wzrośnie do 100.

## Uruchomienie
```bash
cd gatekeeperSim
mkdir -p out
javac -d out src/gatekeeperSim/*.java
java -cp out gatekeeperSim.Main
```
