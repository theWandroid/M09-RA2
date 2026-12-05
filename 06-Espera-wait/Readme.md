# Activitat 06: Espera amb wait i notifyAll

## Descripció

Es tracta d'una simulació de reserves amb un esdeveniment de 5 places i 10 assistents.

Cada assistent és un fil que intenta reservar o cancel·lar una reserva i després espera un temps aleatori d’entre 0 i 1.000 mil·lisegons.

Els mètodes de reserva i cancel·lació estan sincronitzats sobre el mateix esdeveniment per protegir la llista i les places disponibles.

Quan no queden places, l’assistent espera amb `wait()`. Quan es cancel·la una reserva vàlida, s’allibera una plaça i s’avisa els fils amb `notifyAll()`.

## 1. Per què s’atura l’execució al cap d’un temps?

El programa pot deixar de mostrar missatges perquè tots els assistents queden esperant dins de `wait()` quan intenten reservar i no queden places.

En aquesta implementació, un assistent pot tenir diverses reserves. Per tant, encara que tingui una reserva anterior, pot intentar fer-ne una altra i quedar esperant.

Si tots els assistents queden en aquesta situació, ningú pot continuar el seu bucle per cancel·lar una reserva. No s’allibera cap plaça ni s’executa `notifyAll()`.

`wait()` allibera el pany de l’esdeveniment mentre el fil espera. Per tant, el problema no és que un assistent mantingui el pany, sinó que tots esperen una plaça que ningú pot alliberar.

La comprovació es fa amb un `while`:

```java
while (placesDisponibles == 0) {
    System.out.println(
        assistent.getName()
        + " està esperant una plaça disponible."
    );

    wait();
}
```

Quan un fil es desperta, ha de recuperar el pany i comprovar de nou si queden places. L’avís no li garanteix una plaça, perquè un altre assistent pot haver-la ocupat abans.

### Ampliació: finalització del programa

He afegit una comprovació a `Organitzador` que consulta si tots els assistents estan en estat `WAITING`.

En aquesta simulació, els assistents entren en aquest estat quan esperen dins de `wait()`. Les pauses amb `sleep()` corresponen a l’estat `TIMED_WAITING`.

Quan tots estan esperant, l’organitzador mostra un missatge, els interromp amb `interrupt()` i espera que acabin amb `join()`.

Aquesta comprovació és una ampliació per observar i finalitzar la simulació.

## 2. Què passa si canviem les probabilitats?

### 70% de reserves i 30% de cancel·lacions

He modificat la condició així:

```java
if (random.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

`nextInt(100)` genera un enter del 0 al 99. Hi ha 70 valors menors que 70, de manera que la probabilitat de reservar és del 70%.

En la prova, les cinc places s’han ocupat abans de la primera cancel·lació. Algunes cancel·lacions han permès noves reserves, però finalment tots els assistents han quedat esperant i l’organitzador ha finalitzat el programa.

Fragments de la sortida real, en ordre:

```text
Assistent-1 ha fet una reserva. Places disponibles: 4
Assistent-2 ha fet una reserva. Places disponibles: 3
Assistent-3 ha fet una reserva. Places disponibles: 2
Assistent-4 ha fet una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-6 està esperant una plaça disponible.
Assistent-7 està esperant una plaça disponible.
```

Més endavant:

```text
Assistent-3 ha cancel·lat una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
```

Al final:

```text
Assistent-7 està esperant una plaça disponible.
Assistent-3 està esperant una plaça disponible.
Tots els assistents esperen per reservar i no queden places. Finalitzem el programa.
```

Una probabilitat més alta de reservar afavoreix que les places s’omplin, però l’ordre concret i el temps fins a l’espera de tots els fils poden variar entre execucions.

### 30% de reserves i 70% de cancel·lacions

He modificat la condició així:

```java
if (random.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

En aquest cas, 30 dels 100 valors possibles provoquen una reserva i els altres 70 provoquen un intent de cancel·lació.

Durant la prova he observat molts intents de cancel·lar reserves inexistents. Les cancel·lacions vàlides alliberaven places i permetien que altres assistents reservessin.

Fragments de la sortida:

```text
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 ha fet una reserva. Places disponibles: 4
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-4 ha fet una reserva. Places disponibles: 3
```

Més endavant:

```text
Assistent-1 ha cancel·lat una reserva. Places disponibles: 1
Assistent-6 ha fet una reserva. Places disponibles: 0
```

El programa ha continuat executant-se i he aturat la prova manualment. No he observat el missatge de finalització automàtica.

Això no demostra que aquesta configuració no pugui deixar tots els assistents esperant. Les decisions són aleatòries i no hi ha un temps fix perquè passi.

## 3. Per què cal una llista i no només un comptador de reserves?

Un comptador permet saber quantes reserves hi ha, però no permet saber a qui pertanyen.

La llista guarda els assistents que han reservat. Així puc comprovar si un assistent té una reserva abans de cancel·lar-la.

Si un assistent sense reserva pogués cancel·lar i incrementar les places, el recompte seria incorrecte i podria superar la capacitat de l’esdeveniment.
