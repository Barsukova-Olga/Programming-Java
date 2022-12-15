import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class FastBufferedReader extends Reader {

    private static final int BUFFER_SIZE = 8192;
    private final Reader in;
    private final char[] buffer;
    private int nChars, nextChar;

    public FastBufferedReader(Reader in) {
        this.in = in;
        buffer = new char[BUFFER_SIZE];
        nextChar = nChars = 0;
    }

    @Override
    public int read() throws IOException {
        if (nextChar < nChars) {
            return buffer[nextChar++];
        }
        nChars = in.read(buffer);
        if (nChars == -1) {
            return -1;
        }
        nextChar = 0;
        return  buffer[nextChar++];
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        if (off+len>cbuf.length) {
            int min = Math.min(len, nChars - nextChar);
            System.arraycopy(buffer,nextChar, cbuf, off, min);
            return min;
        }else {
            return -1;
        }
    }

    @Override
    public void close() throws IOException {
        in.close();
    }
}
