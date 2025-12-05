package hn.com.tigo.ocep.common.converter.json;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

public class JSONConverter<T> {

	private static Gson _gson = new Gson();

	public List<T> convertFrom(final String message, final Class<T> clase) {
		final T event = _gson.fromJson(message, clase);
		final List<T> events = new ArrayList<T>(1);
		events.add(event);

		return events;
	}

	public String convertTo(final Object inputEvent) {
		final String message = _gson.toJson(inputEvent);

		return message;
	}

}