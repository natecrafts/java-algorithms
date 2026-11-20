package com.natecrafts.io;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class OutputWriter {
    OutputStream stream;
    byte[] buf;
    int ptr;

    public OutputWriter(OutputStream stream) {
        this.stream = stream;
        this.buf = new byte[65536];
        this.ptr = 0;
    }

    public OutputWriter print(long x) {
        // NOTE: A long is at most 20 bytes (including the sign).
        // Flush buf if buf has less than 20 empty bytes left.
        if (ptr + 20 > buf.length) {
            flushBuf();
        }
        boolean neg = x < 0;
        if (!neg) {
            // NOTE: Make x negative instead of positive.
            // This is to avoid the special case of
            // LONG.MIN_VALUE causing an overflow if converted
            // to its positive absolute value.
            x = -x;
        } else {
            buf[ptr++] = '-';
        }
        int offset = ptr;
        int size = 0;
        // NOTE: Use a do-while here to handle the x == 0 case.
        do {
            // NOTE: Use - here because x % 10 is negative.
            byte b = (byte) ('0' - (x % 10));
            x /= 10;
            buf[offset + size] = b;
            size++;
        } while (x != 0);
        for (int i = 0; i < (size >> 1); i++) {
            int j = size - i - 1;
            byte b = buf[offset + i];
            buf[offset + i] = buf[offset + j];
            buf[offset + j] = b;
        }
        ptr += size;
        return this;
    }

    public OutputWriter print(double d, int nDigits) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            print(Double.toString(d));
            return this;
        }
        BigDecimal bd = BigDecimal.valueOf(d).setScale(nDigits, RoundingMode.HALF_UP);
        print(bd.toPlainString());
        return this;
    }

    public OutputWriter print(char c) {
        if (ptr == buf.length) {
            flushBuf();
        }
        buf[ptr++] = (byte) c;
        return this;
    }

    public OutputWriter print(String s) {
        int n = s.length();
        int i = 0;
        while (i < n) {
            if (ptr == buf.length) {
                flushBuf();
            }
            int copySize = Math.min(buf.length - ptr, n - i);
            for (int j = 0; j < copySize; j++) {
                buf[ptr++] = (byte) s.charAt(i + j);
            }
            i += copySize;
        }
        return this;
    }

    public OutputWriter println() {
        return print('\n');
    }

    public OutputWriter println(long x) {
        return print(x).print('\n');
    }

    public OutputWriter println(double d, int nDigits) {
        return print(d, nDigits).print('\n');
    }

    public OutputWriter println(char c) {
        return print(c).print('\n');
    }

    public OutputWriter println(String s) {
        return print(s).print('\n');
    }

    private void flushBuf() {
        try {
            stream.write(buf, 0, ptr);
            ptr = 0;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public OutputWriter flush() {
        // Flush both this writer's own buffer and the output stream's
        // internal buffer.
        flushBuf();
        try {
            stream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public void close() {
        flushBuf();
        try {
            stream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
