package co.edu.unbosque.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;

import co.edu.unbosque.model.ProblemaDTO;

public class ProblemaService {
	
	private static final HttpClient httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1)
			.connectTimeout(Duration.ofSeconds(10)).build();
	
	public static List<ProblemaDTO> doGetAll(String url) {
		HttpRequest request = HttpRequest.newBuilder().GET().uri(URI.create(url))
				.setHeader("User-Agent", "Java 11 HttpClient Bot").header("Content-Type", "application/json").build();

		HttpResponse<String> response = null;
		try {
			response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println("get status code -> " + response.statusCode());
		String json = response.body();
		Gson g = new Gson();
		ProblemaDTO[] temps = g.fromJson(json, ProblemaDTO[].class);

		if (temps == null) {
			System.out.println("No se pudieron parsear los problemas (temps es null).");
			return new ArrayList<>();
		}

		return new ArrayList<>(Arrays.asList(temps));

	}
	
	public static String doPost(String url, String json) {
		HttpRequest request = HttpRequest.newBuilder().POST(HttpRequest.BodyPublishers.ofString(json))
				.uri(URI.create(url)).setHeader("User-Agent", "Java 11 HttpClient Bot")
				.header("Content-Type", "application/json").build();

		HttpResponse<String> response = null;
		try {
			response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
		} catch (InterruptedException | IOException e) {
			e.printStackTrace();
			return "500\nError de conexión con el servidor";
		}
		System.out.println("post status code -> " + response.statusCode());

		return response.statusCode() + "\n" + response.body();
	}
	
	public static String doDelete(Long id, String url) {
		HttpRequest request = HttpRequest.newBuilder().DELETE().uri(URI.create(url + id)).build();

		try {
			HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
			return response.statusCode() + "\n" + response.body();
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
			return "500\nError de conexión con el servidor";
		}
	}

}