package com.salable.sdk;

import com.microsoft.kiota.serialization.JsonParseNodeFactory;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeFactory;
import com.microsoft.kiota.serialization.ParseNodeFactoryRegistry;
import jakarta.annotation.Nonnull;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Reads a JSON body when a response is labeled text/plain.
 *
 * <p>Kiota's text parser rejects objects, which surfaces as a parse error on create and update
 * calls that return JSON with a text/plain content type.
 */
final class JsonFallbackParseNodeFactory implements ParseNodeFactory {
  private final JsonParseNodeFactory json = new JsonParseNodeFactory();

  @Override
  @Nonnull
  public String getValidContentType() {
    throw new UnsupportedOperationException("the factory supports multiple content types");
  }

  @Override
  @Nonnull
  public ParseNode getParseNode(@Nonnull String contentType, @Nonnull InputStream rawResponse) {
    String mediaType = contentType.split(";", 2)[0].trim().toLowerCase(Locale.ROOT);
    if ("text/plain".equals(mediaType)) {
      byte[] content = readAll(rawResponse);
      if (looksLikeJson(content)) {
        return json.getParseNode("application/json", new ByteArrayInputStream(content));
      }
      String snippet = new String(content, StandardCharsets.UTF_8).trim();
      if (snippet.length() > 200) {
        snippet = snippet.substring(0, 200);
      }
      throw new IllegalArgumentException(
          "salable: server returned text/plain instead of JSON: " + snippet);
    }
    return ParseNodeFactoryRegistry.defaultInstance.getParseNode(contentType, rawResponse);
  }

  private static byte[] readAll(InputStream rawResponse) {
    try {
      return rawResponse.readAllBytes();
    } catch (IOException exception) {
      throw new UncheckedIOException(exception);
    }
  }

  private static boolean looksLikeJson(byte[] content) {
    int index = 0;
    while (index < content.length && isAsciiWhitespace(content[index])) {
      index++;
    }
    return index < content.length && (content[index] == '{' || content[index] == '[');
  }

  private static boolean isAsciiWhitespace(byte value) {
    return value == ' ' || value == '\n' || value == '\r' || value == '\t';
  }
}
