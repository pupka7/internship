package ru.aston.hometask.module2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Main {

	public static void main(String[] args) {

		List<Student> students = parseStudent("students.txt");
		if (students.isEmpty()) {
			System.out.println("Список студентов пуст или файл не найден");
			return;
		}

		System.out.println("Стрим:");

		students.stream().peek(student -> System.out.println(student))
				.flatMap(student -> student.getBooks().<Book>stream()).sorted(Comparator.comparing(Book::getPages))
				.distinct().filter(book -> book.getYear() > 2000).limit(3).map(Book::getYear).findFirst()
				.ifPresentOrElse(year -> System.out.println("Найдена книга, год выпуска: " + year),
						() -> System.out.println("Такая книга отсутствует"));
	}

	public static List<Student> parseStudent(String fileName) {
		Path path = Paths.get(fileName);

		if (!Files.exists(path)) {
			System.err.println("Файл " + fileName + " не существует!");
			return List.of();
		}

		try (var linesStream = Files.lines(path)) {
			return linesStream.map(line -> {
				String[] parts = line.split("=");
				if (parts.length < 2)
					return null;

				String name = parts[0];
				List<Book> bookList = Arrays.stream(parts[1].split(";")).map(bookStr -> {
					try {
						String[] bData = bookStr.split("/");

						return new Book(bData[0], Integer.parseInt(bData[1].trim()), Integer.parseInt(bData[2].trim()));
					} catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
						System.err.println("Предупреждение: Ошибка парсинга книги [" + bookStr + "] у студента " + name
								+ ". Книга пропущена.");
						return null;
					}
				}).filter(Objects::nonNull).toList();

				return new Student(name, bookList);
			}).filter(Objects::nonNull).toList();
		} catch (IOException e) {
			System.err.println("Критическая ошибка ввода-вывода: " + e.getMessage());
			return List.of();
		}
	}
}