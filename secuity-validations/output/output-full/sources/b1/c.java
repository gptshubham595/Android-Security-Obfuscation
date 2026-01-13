package b1;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static int a(float f4, int i4, int i5) {
        return (Float.hashCode(f4) + i4) * i5;
    }

    public static int b(int i4, int i5, int i6) {
        return (Integer.hashCode(i4) + i5) * i6;
    }

    public static int c(int i4, int i5, long j4) {
        return (Long.hashCode(j4) + i4) * i5;
    }

    public static d3.d d(String str) {
        y0.a.c(str);
        return new d3.d();
    }

    public static String e(String str, int i4, String str2, int i5) {
        return str + i4 + str2 + i5;
    }

    public static void f(int i4, int i5, int i6, int i7, int i8) {
        o.d.a(i4);
        o.d.a(i5);
        o.d.a(i6);
        o.d.a(i7);
        o.d.a(i8);
    }

    public static void g(long j4, StringBuilder sb, String str) {
        sb.append((Object) n0.l.i(j4));
        sb.append(str);
    }

    public static /* synthetic */ void h(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z4 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z4) {
                    executorService.shutdownNow();
                    z4 = true;
                }
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void i(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }
}
