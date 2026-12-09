package com.alexmorph.importer.bbmodel;

import com.alexmorph.importer.ImportContext;
import com.alexmorph.importer.ModelImporter;
import com.alexmorph.model.MorphModel;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/** Blockbench importer placeholder; full JSON/UV/animation conversion is a later milestone. */
public final class BBModelImporter implements ModelImporter {
    @Override public String formatId() { return "blockbench"; }
    @Override public boolean supports(String name) {
        return name != null && name.toLowerCase(Locale.ROOT).endsWith(".bbmodel");
    }
    @Override public MorphModel importModel(InputStream input, ImportContext context) throws IOException {
        throw new IOException("Blockbench parser is not implemented in foundation 0.1.0");
    }
}
