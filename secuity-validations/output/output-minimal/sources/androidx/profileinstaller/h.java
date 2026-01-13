package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.c f1209a = androidx.concurrent.futures.c.o();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f1210b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static c f1211c = null;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f1212a;

        /* renamed from: b, reason: collision with root package name */
        final int f1213b;

        /* renamed from: c, reason: collision with root package name */
        final long f1214c;

        /* renamed from: d, reason: collision with root package name */
        final long f1215d;

        b(int i5, int i6, long j5, long j6) {
            this.f1212a = i5;
            this.f1213b = i6;
            this.f1214c = j5;
            this.f1215d = j6;
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f1212a);
                dataOutputStream.writeInt(this.f1213b);
                dataOutputStream.writeLong(this.f1214c);
                dataOutputStream.writeLong(this.f1215d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f1213b == bVar.f1213b && this.f1214c == bVar.f1214c && this.f1212a == bVar.f1212a && this.f1215d == bVar.f1215d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f1213b), Long.valueOf(this.f1214c), Integer.valueOf(this.f1212a), Long.valueOf(this.f1215d));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final int f1216a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f1217b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f1218c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f1219d;

        c(int i5, boolean z4, boolean z5, boolean z6) {
            this.f1216a = i5;
            this.f1218c = z5;
            this.f1217b = z4;
            this.f1219d = z6;
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i5, boolean z4, boolean z5, boolean z6) {
        c cVar = new c(i5, z4, z5, z6);
        f1211c = cVar;
        f1209a.m(cVar);
        return f1211c;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.profileinstaller.h.c c(android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.h.c(android.content.Context, boolean):androidx.profileinstaller.h$c");
    }
}
