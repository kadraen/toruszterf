# tórusz térfogata

konzolos program, a szit.hu 0319-es feladata. bekéri a generáló kör sugarát (r) és a
forgástengely–középpont távolságot (R), és kiszámolja a térfogatot: `V = 2·π²·R·r²`.

maven-projekt, a forrás a `com.example` csomagban.

futtatás (jdk 17+):

    mvn compile exec:java

menü: számítás, névjegy, kilépés. a bevitel vesszőt és pontot is elfogad, és csak pozitív
számot enged át. a kimenet színes; `NO_COLOR=1`-gyel kikapcsolható.
