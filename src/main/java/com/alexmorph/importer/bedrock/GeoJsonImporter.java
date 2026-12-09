package com.alexmorph.importer.bedrock;

import com.alexmorph.importer.ImportContext;
import com.alexmorph.importer.ModelImporter;
import com.alexmorph.model.MorphModel;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/** Bedrock geometry importer placeholder; full geometry conversion is a later milestone. */
public final class GeoJsonImporter implements ModelImporter {
    @Override public String formatId() { return "bedrock-geo"; }
    @Override public boolean supports(String name) {
        return name != null && name.toLowerCase(Locale.ROOT).endsWith(".geo.json");
    }
    @Override public MorphModel importModel(InputStream input, ImportContext context) throws IOException {
        throw new IOException("Bedrock geo parser is not implemented in foundation 0.1.0");
    }
}
