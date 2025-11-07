package com.example.libraryapp;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddEditBookActivity extends AppCompatActivity {

    EditText etTitle, etAuthor, etGenre, etYear;
    Button btnSave;
    BookDatabaseHelper dbHelper;
    int bookId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_book);

        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etGenre = findViewById(R.id.etGenre);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new BookDatabaseHelper(this);

        if (getIntent().hasExtra("bookId")) {
            bookId = getIntent().getIntExtra("bookId", -1);
            loadBookData(bookId);
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String title = etTitle.getText().toString();
                String author = etAuthor.getText().toString();
                String genre = etGenre.getText().toString();
                int year = Integer.parseInt(etYear.getText().toString());

                if (bookId == -1) {
                    dbHelper.addBook(title, author, genre, year);
                    Toast.makeText(AddEditBookActivity.this, "Book added", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.updateBook(bookId, title, author, genre, year);
                    Toast.makeText(AddEditBookActivity.this, "Book updated", Toast.LENGTH_SHORT).show();
                }
                finish();
            }
        });
    }

    private void loadBookData(int id) {
        Cursor cursor = dbHelper.getAllBooks();
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    int currentId = cursor.getInt(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_ID));
                    if (currentId == id) {
                        etTitle.setText(cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_TITLE)));
                        etAuthor.setText(cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_AUTHOR)));
                        etGenre.setText(cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_GENRE)));
                        int year = cursor.getInt(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_YEAR));
                        etYear.setText(String.valueOf(year));
                        break;
                    }
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
    }
}
