
package com.mycompany.loginusario.igu;

import com.mycompany.loginusario.logica.ControladoraLogica;
import com.mycompany.loginusario.logica.User;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PrincipalAdmin extends javax.swing.JFrame {
    ControladoraLogica control=null;
    User usr=null;
    
    public PrincipalAdmin(ControladoraLogica control,User usr) {
        initComponents();
        this.control=control;
        this.usr=usr;
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAdmin = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnEditarUser = new javax.swing.JButton();
        btnCrearUser = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        btnBorrarUser = new javax.swing.JButton();
        btnRecargarTabla = new javax.swing.JButton();
        txtTipoUser = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 0, 36)); // NOI18N
        jLabel1.setText("Sistema Administrador de Usuarios");

        tablaAdmin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tablaAdmin);

        btnEditarUser.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnEditarUser.setText("Editar Usuario");
        btnEditarUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarUserActionPerformed(evt);
            }
        });

        btnCrearUser.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnCrearUser.setText("Crear Nuevo Usuario");
        btnCrearUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearUserActionPerformed(evt);
            }
        });

        btnSalir.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        btnBorrarUser.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnBorrarUser.setText("Borrar Usuario");
        btnBorrarUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBorrarUserActionPerformed(evt);
            }
        });

        btnRecargarTabla.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnRecargarTabla.setText("Recargar Tabla");
        btnRecargarTabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecargarTablaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnEditarUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnCrearUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnBorrarUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnRecargarTabla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnCrearUser, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEditarUser, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBorrarUser, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRecargarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        txtTipoUser.setEditable(false);
        txtTipoUser.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        txtTipoUser.setBorder(null);
        txtTipoUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTipoUserActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 584, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 524, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtTipoUser, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(txtTipoUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
       this.txtTipoUser.setText(usr.getName());
       cargarTabla();
    }//GEN-LAST:event_formWindowOpened

    private void txtTipoUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTipoUserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTipoUserActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnRecargarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecargarTablaActionPerformed
       cargarTabla();
    }//GEN-LAST:event_btnRecargarTablaActionPerformed

    private void btnCrearUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearUserActionPerformed
        AltasUsuarios pantallaAltaUsuarios = new AltasUsuarios(control);
        pantallaAltaUsuarios.setVisible(true);
        pantallaAltaUsuarios.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_btnCrearUserActionPerformed

    private void btnBorrarUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarUserActionPerformed
        //validar que la tabla tiene elementos
        if(tablaAdmin.getRowCount()>0){
            //Controlar que se haya seleccionado una fila de la tabla para eliminar 
            //Si no hay nada sleccionado devulve -1
            if(tablaAdmin.getSelectedRow()!=-1){
                //obtenemos la ID del elemento a eliminar
                int id_usuario = Integer.parseInt(String.valueOf(tablaAdmin.getValueAt(tablaAdmin.getSelectedRow(),0)));
                
                //Llamamos al metodo borrar de la ControladoraLogica
                control.borrarUsuario(id_usuario);
                
                //avisar al usuario que se borro correctamente
                mostrarMensaje("Se ha eliminado el usuario correctamente", "info", "Eliminacion exitosa");
                //Actualizamos la tabla
                cargarTabla();
            }else{
                
                //avisar al usuario no selecciono ningun registro
                mostrarMensaje("No seleccionaste ningun registro", "error", "Error al borrar");
            
            }
        }else{
            //avisar al usuario que se borro correctamente
                mostrarMensaje("La tabla está vacia", "error", "La tabla esta vacía");
        }
            
    }//GEN-LAST:event_btnBorrarUserActionPerformed

    private void btnEditarUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarUserActionPerformed
        //validar que la tabla tiene elementos
        if(tablaAdmin.getRowCount()>0){
            //Controlar que se haya seleccionado una fila de la tabla para eliminar 
            //Si no hay nada sleccionado devulve -1
            if(tablaAdmin.getSelectedRow()!=-1){
                //obtenemos la ID del elemento a EDITAR
                int id_usuario = Integer.parseInt(String.valueOf(tablaAdmin.getValueAt(tablaAdmin.getSelectedRow(),0)));
                
                //Llamamos a la ventana de edicion
                EdiUsuarios panEdicion = new EdiUsuarios(control, id_usuario);
                panEdicion.setVisible(true);
                panEdicion.setLocationRelativeTo(null);
                
                
            }else{
                
                //avisar al usuario no selecciono ningun registro
                mostrarMensaje("No selcciono ningun registro", "error", "Error al editar");
            
            }
        }else{
            //avisar al usuario que se borro correctamente
                mostrarMensaje("La tabla está vacia", "error", "Error al editar");
        }
       
    }//GEN-LAST:event_btnEditarUserActionPerformed
//funcion para los popUp de mensajes de informacion
    public void mostrarMensaje(String mensaje, String tipoMensaje, String titulo) {
        //PopUp para decir que ya se han eliminado los datos
        JOptionPane optionPane = new JOptionPane(mensaje);
        if (tipoMensaje.equalsIgnoreCase("Info")){
            optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        }
        else if(tipoMensaje.equalsIgnoreCase("Error")){
            optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);        
        }
        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);

    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBorrarUser;
    private javax.swing.JButton btnCrearUser;
    private javax.swing.JButton btnEditarUser;
    private javax.swing.JButton btnRecargarTabla;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaAdmin;
    private javax.swing.JTextField txtTipoUser;
    // End of variables declaration//GEN-END:variables

    private void cargarTabla() {
        //definir el modelo que queremos que teng la tabla (la configuracion)
        DefaultTableModel modeloTabla = new DefaultTableModel() {
            //que fila y columna no sean editables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        //nombres de las columnas
        String titulos[] = {"Id", "Usuario", "Rol"};
        //asignamos los titulos a la tabla
        modeloTabla.setColumnIdentifiers(titulos);
        //traer de la DB ala lista de Usuarios
        List<User> listaUsuarios = control.traerUsuarios();
        //preguntamos si la lista está vacía
        if ( listaUsuarios!=null){
            //recorrer la lista
            for (User usu : listaUsuarios) {
                Object[] objeto= {usu.getId(),usu.getName(),usu.getUnRol().getNombreRol()};
                //agregamos cada registro encontrado
                modeloTabla.addRow(objeto);                
            }
        }    
        //Cargamos la tabla confidurada a la tabla de la pantalla
        tablaAdmin.setModel(modeloTabla);
        
    }
}
