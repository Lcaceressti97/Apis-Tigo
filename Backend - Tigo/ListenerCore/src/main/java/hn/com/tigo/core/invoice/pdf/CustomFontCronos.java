package hn.com.tigo.core.invoice.pdf;

import com.itextpdf.io.font.FontConstants;
import com.itextpdf.io.font.FontProgram;
import com.itextpdf.io.font.FontProgramFactory;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;

/**
 * CustomFont.
 *
 * @author Yuny Rene Rodriguez Perez {@literal<mailto: yrodriguez@hightech-corp.com />}
 * @version  1.0.0
 * @since 01-03-2023 05:07:03 PM 2023
 */
public class CustomFontCronos {

	/** The font. */
	PdfFont font = null;
	
	/** The font bold. */
	PdfFont fontBold = null;

	/**
	 * Instantiates a new custom font.
	 */
	public CustomFontCronos() {
		String fontName = "./properties/InvoiceProcessListener/Cronos-Pro_12459.ttf";
		String fontNameBold = "./properties/InvoiceProcessListener/Cronos-Pro-Bold_12435.ttf";
		try {
			FontProgram fontProgram = FontProgramFactory.createFont(fontName);
			font = PdfFontFactory.createFont(fontProgram, PdfEncodings.WINANSI, true);
			FontProgram fontProgramBold = FontProgramFactory.createFont(fontNameBold);
			fontBold = PdfFontFactory.createFont(fontProgramBold, PdfEncodings.WINANSI, true);
		} catch (Exception ex) {
			font = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
			fontBold = PageContent.getPdfFont(FontConstants.TIMES_ROMAN);
		}
	}

}
