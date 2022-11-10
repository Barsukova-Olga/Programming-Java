import java.io.*;
import java.util.NoSuchElementException;

/**
 * Class for buffered reading int and double values
 */
class FastScanner implements AutoCloseable {
    private final FastBufferedReader reader;

    /**
     * call this method to initialize reader for InputStream
     */
    public FastScanner(InputStream input) {
        reader = new FastBufferedReader(new InputStreamReader(input));
    }

    public FastScanner(String s) {
        reader = new FastBufferedReader(new StringReader(s));
    }

    public String nextLineNoThrow() throws IOException {
        int read = reader.read();
        if (read == -1) {
            return null;
        }
        if (read == '\n') {
            return "";
        }
        StringBuilder sb = new StringBuilder(Character.toString(read));
        while ((read = reader.read()) != -1 && read != '\n') {
            sb.append((char) read);
        }
        return sb.toString();
    }

    public String nextLine() throws IOException {
        String nextLine = nextLineNoThrow();
        if (nextLine == null) {
            throw new NoSuchElementException();
        } else {
            return nextLine;
        }
    }

    public boolean hasNextLine() throws IOException {
        reader.mark(1000000);
        if (reader.read() == -1) {
            reader.reset();
            return false;
        } else {
            reader.reset();
            return true;
        }
    }

    private int skipWhitespaces() throws IOException {
        int read;
        while ((read = reader.read()) != -1) {
            if (!Character.isWhitespace(read)) {
                break;
            }
        }
        return read;
    }

    private int skipWhitespacesWspp() throws IOException {
        int read;
        while ((read = reader.read()) != -1) {
            if (Character.isLetter(read) | (read == '\'') | Character.DASH_PUNCTUATION == Character.getType(read)) {
                break;
            }
        }
        return read;
    }


    public String nextNoThrow() throws IOException {
        int c = skipWhitespaces();
        int read;
        if (c != -1) {
            StringBuilder sb = new StringBuilder(Character.toString(c));
            while ((read = reader.read()) != -1 && !Character.isWhitespace(read)) {
                sb.append((char) read);
            }
            return sb.toString();
        } else {
            return null;
        }
    }

    public String nextNoThrowWspp() throws IOException {
        int c = skipWhitespacesWspp();
        int read;
        if (c != -1) {
            StringBuilder sb = new StringBuilder(Character.toString(c));
            while ((read = reader.read()) != -1 && (Character.isLetter(read) | (read == '\'') | Character.DASH_PUNCTUATION == Character.getType(read))) {
                sb.append((char) read);
            }
            return sb.toString();
        } else {
            return null;
        }
    }

    public String next() throws IOException {
        String next = nextNoThrow();
        if (next == null) {
            throw new NoSuchElementException();
        } else {
            return next;
        }
    }

    public boolean hasNext() throws IOException {
        reader.mark(1000000);
        boolean result;
        result = nextNoThrow() != null;
        reader.reset();
        return result;
    }


    public boolean hasNextInt(int radix) throws IOException {
        reader.mark(1000000);
        boolean result;
        result = nextIntNoThrow(radix) != (long) Integer.MIN_VALUE - 1;
        reader.reset();
        return result;
    }

    public long nextIntNoThrow(int radix) throws IOException {
        String nextIntStr;
        while ((nextIntStr = nextNoThrow()) != null) {
            if (isNumber(nextIntStr, radix)) {
                return Integer.parseInt(nextIntStr, radix);
            }

        }
        return (long) Integer.MIN_VALUE - 1;
    }

    public int nextInt() throws IOException {
        return nextInt(10);
    }

    public boolean hasNextInt() throws IOException {
        return hasNextInt(10);
    }

    public int nextInt(int radix) throws IOException {
        long nextInt = nextIntNoThrow(radix);
        if (nextInt == (long) Integer.MIN_VALUE - 1) {
            throw new NoSuchElementException();
        } else {
            return (int) nextInt;
        }
    }

    public boolean hasNextLong(int radix) throws IOException {
        reader.mark(1000000);
        boolean result;
        result = nextIntNoThrow(radix) != (long) Integer.MIN_VALUE - 1;
        reader.reset();
        return result;
    }



    public long nextLong(int radix) throws IOException {
        String nextLongStr;
        while ((nextLongStr = nextNoThrow()) != null) {
            try {
                return Long.parseLong(nextLongStr, radix);
            } catch (NumberFormatException ignore){

            }

        }
        throw new NoSuchElementException();
    }
    private boolean isNumber(String s, int radix) {
        try {
            Long.parseLong(s, radix);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }

}