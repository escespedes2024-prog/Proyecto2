package com.example.proyecto2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DBUser extends SQLiteOpenHelper {
    public DBUser(@Nullable Context context){
        super(context, "User.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE roles("+
                "id INTEGER PRIMARY KEY AUTOINCREMENT"+
                """)");

        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                "nombre TEXT, "+
                "apellido TEXT,"+
                "correo TEXT UNIQUE, "+
                "contrasena TEXT, "+
                "telefono TEXT, "+
                "fecha_nac TEXT,"+
                "verificado INTEGER DEFAULT 0)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    public boolean insertarUsuario(String nombre, String apellido, String correo,String contrasena,String telefono,String fecha_nac,String Verificado){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("correo", correo);
        valores.put("contrasena", contrasena);
        valores.put("telefono", telefono);
        valores.put("fecha_nac", fecha_nac);
        valores.put("verificado", Verificado);

        long resultado = db.insert("usuarios", null, valores);
        db.close();
        return resultado != -1;
    }

    public boolean insertarUsuario(String nombre, String apellido, String correo,String contrasena,String telefono,String fecha_nac){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("correo", correo);
        valores.put("contrasena", contrasena);
        valores.put("telefono", telefono);
        valores.put("fecha_nac", fecha_nac);

        long resultado = db.insert("usuarios", null, valores);
        db.close();
        return resultado != -1;
    }

    public boolean insertarUsuario(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", usuario.getNombre());
        valores.put("apellido", usuario.getApellido());
        valores.put("correo", usuario.getCorreo());
        valores.put("contrasena", usuario.getContrasena());

        if (usuario.getTelefono() != null) {
            valores.put("telefono", usuario.getTelefono());
        } else {
            valores.put("telefono", "");
        }

        if (usuario.getFecha_nac() != null) {
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            String fechaFormateada = formato.format(usuario.getFecha_nac());
            valores.put("fecha_nac", fechaFormateada);
        } else {
            valores.put("fecha_nac", "");
        }

        // ✅ CORREGIDO: Cambiado de "usuario" a "usuarios"
        long resultado = db.insert("usuarios", null, valores);
        db.close();
        return resultado != -1;
    }

    public List<Usuario> obtenerUsuarios() {
        List<Usuario> usuariosList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT * FROM usuarios", null);
            if (cursor.moveToFirst()) {
                do {
                    Usuario usuario = new Usuario();
                    usuario.setNombre(cursor.getString(cursor.getColumnIndexOrThrow("nombre")));
                    usuario.setApellido(cursor.getString(cursor.getColumnIndexOrThrow("apellido")));
                    usuario.setCorreo(cursor.getString(cursor.getColumnIndexOrThrow("correo")));
                    usuario.setContrasena(cursor.getString(cursor.getColumnIndexOrThrow("contrasena")));
                    usuario.setTelefono(cursor.getString(cursor.getColumnIndexOrThrow("telefono")));
                    usuario.setFecha_nac(cursor.getString(cursor.getColumnIndexOrThrow("fecha_nac")));
                    usuariosList.add(usuario);
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return usuariosList;
    }
}
