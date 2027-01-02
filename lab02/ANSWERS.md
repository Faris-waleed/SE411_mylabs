# Lab 02 - Answers

## Part 1

**Prediction** — The cast in `String second = (String) grade.get();` will fail at run time. The compiler sees an Object, but the box contains an Integer.

**Result** — Line 12 printed no grade because the cast threw ClassCastException after the name was printed. With Box<Integer>, assigning grade.get() to a String fails at compile time. Using Integer for the second variable prints 87.

## Part 3

The compiler reported `cannot find symbol` for `compareTo(T)`. An unbounded T only guarantees the methods of Object. The bound `T extends Comparable<T>` lets us compare two items of type T.

## Part 4

**Prediction** — Java will reject a List<Integer> argument because a List<Number> parameter would also allow other kinds of numbers.

**Result** — The compiler rejected both the Integer and Double lists. If it accepted a mutable List<Integer> as a List<Number>, the method could add 3.14 and break the promise that every item is an Integer. With `List<? extends Number>`, we can read each item as a Number, but adding 3.14 gives `double cannot be converted to CAP#1` because the exact element type is unknown.

## Home challenge

### Q1. What happens when length comes before trim?

I tried `Pipeline.<String>start().then(s -> s.length()).then(n -> n.trim())` and got this compiler message.

```text
error: cannot find symbol
  symbol:   method trim()
  location: variable n of type Integer
```

The first step produces an Integer, which has no trim() method. Trimming the string before taking its length fixes the error.

### Q2. Why does then need S?

R is the output of the current pipeline and the input to the next step. S lets that step return a different type, like Integer when we take the length of a String. The starting type T stays the same.

### Q3. What if then changed the original pipeline?

Suppose the base adds 1 and I extend it with a step that doubles the result. If then changed the base, running the base on 5 would now give 12 instead of 6. Any other branch built from that base would also include the doubling step.

### Q4. What is lost with a list of wildcard transformers?

In a `List<Transformer<?, ?>>`, each step has unknown input and output types. To pass a result to the next step, I would need an unchecked cast of that next transformer to one accepting the value. The compiler could no longer verify that consecutive steps fit together, so an error could appear at run time.
