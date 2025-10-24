package lista_circular_doble;

public class ListaCircularDoble<T> {
    private NodoDoble<T> inicio, fin;

    public ListaCircularDoble() {
        inicio = null;
        fin = null;
    }

    public ListaCircularDoble(ListaCircularDoble<T> l) {
        if (l.inicio == null) {
            inicio = fin = null;
            return;
        }

        NodoDoble<T> n = l.inicio;
        do {
            this.insertaFin(n.getData()); // cada nodo nuevo
            n = n.getSiguiente();
        } while (n != l.inicio);
    }

    public T eliminar(int indice){
        if(isEmpty()) {return null;}
        if(size() == 1 && indice == 0){
            T dato = inicio.getData();
            inicio = fin = null;
            return dato;
        }
        if(indice < 0 || indice >= size()){
            return null;
        }
        NodoDoble<T> r = inicio;
        int cont = 0;
        while(cont < indice){
            r = r.getSiguiente();
            cont++;
        }
        T dato = r.getData();
        if(cont == 0){
            inicio = r.getSiguiente();
            inicio.setAnterior(fin);
            fin.setSiguiente(inicio);
        }
        else if(cont == size() - 1){
            fin = r.getAnterior();
            fin.setSiguiente(inicio);
            inicio.setAnterior(fin);
        }else {
            r.getAnterior().setSiguiente(r.getSiguiente());
            r.getSiguiente().setAnterior(r.getAnterior());
        }
        return dato;
    }

    public int getIndex(T dato){
        if(isEmpty()) {return -1;}
        NodoDoble<T> r = inicio;
        int cont = 0;
        while(cont < size()){
            if(r.getData().equals(dato)){
                return cont;
            }
            r = r.getSiguiente();
            cont++;
        }
        return -1;
    }

    public boolean isEmpty(){
        return inicio == null;
    }

    public T get(int index) {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("La lista esta vacia");
        }

        int size = size();
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indice fuera de rango");
        }

        NodoDoble<T> n = inicio;
        for (int i = 0; i < index; i++) {
            n = n.getSiguiente();
        }

        return n.getData();
    }

    public NodoDoble<T> getNodoInicio() {
        return inicio;
    }

    public void borrarElementos(){
        inicio = null;
        fin = null;
    }

    public void insertaInicio(T data) {
        NodoDoble<T> n = new NodoDoble<>(data);
        if (inicio == null) {
            inicio = fin = n;
            n.setSiguiente(inicio);
            n.setAnterior(inicio);
        } else {
            n.setSiguiente(inicio);
            n.setAnterior(fin);
            inicio.setAnterior(n);
            fin.setSiguiente(n);
            inicio = n;
        }
    }

    public void insertaFin(T data) {
        NodoDoble<T> n = new NodoDoble<>(data);
        if (inicio == null) {
            inicio = fin = n;
            n.setSiguiente(inicio);
            n.setAnterior(inicio);
        } else {
            n.setSiguiente(inicio);
            n.setAnterior(fin);
            fin.setSiguiente(n);
            inicio.setAnterior(n);
            fin = n;
        }
    }

    public T eliminaInicio() {
        if (inicio == null) {
            return null;
        }
        T data = inicio.getData();

        if (inicio == fin) {
            inicio = fin = null;
        } else {
            fin.setSiguiente(inicio.getSiguiente());
            inicio = inicio.getSiguiente();
            inicio.setAnterior(fin);
        }
        return data;
    }

    public T eliminaFin() {
        if (inicio == null) {
            return null;
        }
        T data = fin.getData();

        if (inicio == fin) {
            inicio = fin = null;
        } else {
            NodoDoble<T> r = fin.getAnterior();
            r.setSiguiente(inicio);
            inicio.setAnterior(r);
            fin = r;
        }
        return data;
    }

    public int size(){
        if (inicio == null) {
            return 0;
        }
        int size = 1;
        NodoDoble<T> n = inicio;
        while(n != fin) {
            n = n.getSiguiente();
            size++;
        }
        return size;
    }


}
