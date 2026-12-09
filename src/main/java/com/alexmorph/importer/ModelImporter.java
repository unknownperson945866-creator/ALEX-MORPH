package com.alexmorph.importer;

import com.alexmorph.model.MorphModel;
import java.io.IOException;
import java.io.InputStream;

public interface ModelImporter {
    String formatId();
    boolean supports(String fileName);
    MorphModel importModel(InputStream input, ImportContext context) throws IOException;
}
