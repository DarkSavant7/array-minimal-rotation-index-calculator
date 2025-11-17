## Just a solution for the task:

```agsl
Задача: минимальный циклический сдвиг для потока байтов

Формулировка.
Дана строка S длиной n (1 ≤ n ≤ 10^7), представленная как поток байтов (каждый символ — значение 0..255). Требуется найти индекс начала лексикографически минимальной циклической перестановки S. При равенстве выбрать наименьший индекс. Индексация 0-based.

Ввод.
•	Первая строка: целое n.
•	Далее — ровно n байтов строки без пробелов/переводов строк, либо с произвольными пробельными разделителями (нужно игнорировать любые, пробелы и читать только первые n байтов-символов 0..255).

Вывод.
Одно число — индекс минимального циклического сдвига.

Ограничения производительности.
•	Время: O(n).
•	Память: ≤ 64 МБ дополнительной памяти (помимо неизбежного буфера ввода). Запрещено создавать S+S, копировать S более одного раза или хранить её как String (UTF-16).
•	Нельзя использовать java.util.Scanner и построчное readLine() — только буферизованный байтовый ввод.
•	Решение должно работать на значениях n вплоть до 10^7.

Примеры.
1.	n=5, S= b a a a a → ответ 1 (сдвиг "aaaab").
2.	n=6, S= c b a c b a → ответ 2 (минимум "abacab" начинается в 2).
3.	n=3, S= z z z → ответ 0 (все равны, берём минимальный индекс).

```

So the Rotator class is a reference implementation of the task.
The SlowNaiveRotator class is a naive implementation of the task which I would do the first:))
Utils are used to generate test cases using the slow but simple algorithm.
I made a custom reader for it but we actually could use just the BufferedReader.


Tests use a csv file with your 3 provided cases + 100 randomly generated cases.
Also they use method source which generates test cases programmatically using the slow method. I did that because of 2 reasons:
1. csv files with lengthy strings are quite big and take gigabytes which is pretty much for git to my mind
2. the default parser from the JUnit 5 can't parse a string larger than 4096 bytes. And we wanted 10^7 so programmatical method tests it