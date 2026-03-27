package com.utils;

import java.io.FileInputStream;

import org.apache.poi.xwpf.usermodel.UnderlinePatterns;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;

public class WordFileReader {

	public static String readDocx(String filePath) {
		StringBuilder content = new StringBuilder();

		try (FileInputStream fis = new FileInputStream(filePath); XWPFDocument document = new XWPFDocument(fis)) {

			for (XWPFParagraph para : document.getParagraphs()) {
				content.append(para.getText()).append("\n");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return content.toString();
	}

	public static String readDocxAsHtml(String filePath) {
		StringBuilder html = new StringBuilder();
		boolean inList = false;
		String listTag = "";

		try (FileInputStream fis = new FileInputStream(filePath); XWPFDocument doc = new XWPFDocument(fis)) {

			for (XWPFParagraph para : doc.getParagraphs()) {

				boolean isBullet = para.getNumFmt() != null;

				if (isBullet && !inList) {
					listTag = para.getNumFmt().equalsIgnoreCase("decimal") ? "ol" : "ul";
					html.append("<").append(listTag).append(">");
					inList = true;
				}

				if (!isBullet && inList) {
					html.append("</").append(listTag).append(">");
					inList = false;
				}

				if (isBullet) {
					html.append("<li>");
				} else {
					html.append("<p>");
				}

				for (XWPFRun run : para.getRuns()) {
					String text = run.text();
					if (text == null)
						continue;

					if (run.isBold())
						html.append("<b>");
					if (run.isItalic())
						html.append("<i>");
					if (run.getUnderline() != UnderlinePatterns.NONE)
						html.append("<u>");

					if (run.getColor() != null) {
						html.append("<span style='color:#").append(run.getColor()).append(";'>");
					}

					html.append(text);

					if (run.getColor() != null)
						html.append("</span>");
					if (run.getUnderline() != UnderlinePatterns.NONE)
						html.append("</u>");
					if (run.isItalic())
						html.append("</i>");
					if (run.isBold())
						html.append("</b>");
				}

				html.append(isBullet ? "</li>" : "</p>");
			}

			if (inList) {
				html.append("</").append(listTag).append(">");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return html.toString();
	}

}
