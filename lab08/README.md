Лабораторна робота №8\
Файлове введення-виведення, серіалізація та винятки в Java\
Варіант - 4. Платформа медіапублікацій.

Структура:
- MediaFileManager - класс, що буде працювати з вводом/виведенням;
- MediaCatalog - каталог публікацій, містить список публікацій та
дає змогу працювати з ним.
- MediaPublication - загальний клас, що характеризує публікації.
- NewsPost, PodcastRelease, VideoDigest - підкласи MediaPublication,
кожен задає власний стан.

Формат текстового файлу:\
NewsPost/PodcastRelease/Videodigest;title;platform;author;source/date/length

UML-діаграма структури наведена на рисунку.\
![class-diagram.png](docs/lab08/class-diagram.png)