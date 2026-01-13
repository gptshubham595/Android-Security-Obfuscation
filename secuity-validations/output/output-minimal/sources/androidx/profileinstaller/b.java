package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final AssetManager f1178a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f1179b;

    /* renamed from: c, reason: collision with root package name */
    private final f.c f1180c;

    /* renamed from: e, reason: collision with root package name */
    private final File f1182e;

    /* renamed from: f, reason: collision with root package name */
    private final String f1183f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1184g;

    /* renamed from: h, reason: collision with root package name */
    private final String f1185h;

    /* renamed from: j, reason: collision with root package name */
    private c[] f1187j;

    /* renamed from: k, reason: collision with root package name */
    private byte[] f1188k;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1186i = false;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f1181d = d();

    public b(AssetManager assetManager, Executor executor, f.c cVar, String str, String str2, String str3, File file) {
        this.f1178a = assetManager;
        this.f1179b = executor;
        this.f1180c = cVar;
        this.f1183f = str;
        this.f1184g = str2;
        this.f1185h = str3;
        this.f1182e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) throws IOException {
        InputStream inputStreamG;
        try {
            inputStreamG = g(this.f1178a, this.f1185h);
        } catch (FileNotFoundException e5) {
            this.f1180c.b(9, e5);
        } catch (IOException e6) {
            this.f1180c.b(7, e6);
        } catch (IllegalStateException e7) {
            this.f1187j = null;
            this.f1180c.b(8, e7);
        }
        if (inputStreamG == null) {
            if (inputStreamG != null) {
                inputStreamG.close();
            }
            return null;
        }
        try {
            this.f1187j = g.r(inputStreamG, g.p(inputStreamG, g.f1208b), bArr, cVarArr);
            inputStreamG.close();
            return this;
        } catch (Throwable th) {
            try {
                inputStreamG.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void c() {
        if (!this.f1186i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            return i.f1220a;
        }
        switch (i5) {
            case 24:
            case 25:
                return i.f1224e;
            case 26:
                return i.f1223d;
            case 27:
                return i.f1222c;
            case 28:
            case 29:
            case 30:
                return i.f1221b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f1184g);
        } catch (FileNotFoundException e5) {
            this.f1180c.b(6, e5);
            return null;
        } catch (IOException e6) {
            this.f1180c.b(7, e6);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f1180c.a(5, null);
            }
            return null;
        }
    }

    private c[] i(InputStream inputStream) throws IOException {
        try {
            try {
                try {
                    c[] cVarArrX = g.x(inputStream, g.p(inputStream, g.f1207a), this.f1183f);
                    try {
                        inputStream.close();
                        return cVarArrX;
                    } catch (IOException e5) {
                        this.f1180c.b(7, e5);
                        return cVarArrX;
                    }
                } catch (IllegalStateException e6) {
                    this.f1180c.b(8, e6);
                    return null;
                }
            } catch (IOException e7) {
                this.f1180c.b(7, e7);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e8) {
                this.f1180c.b(7, e8);
            }
        }
    }

    private static boolean j() {
        int i5 = Build.VERSION.SDK_INT;
        return i5 >= 31 || i5 == 24 || i5 == 25;
    }

    private void k(final int i5, final Object obj) {
        this.f1179b.execute(new Runnable() { // from class: z2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f6260m.f1180c.b(i5, obj);
            }
        });
    }

    public boolean e() {
        if (this.f1181d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f1182e.exists()) {
            try {
                if (!this.f1182e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f1182e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f1186i = true;
        return true;
    }

    public b h() {
        b bVarB;
        c();
        if (this.f1181d != null) {
            InputStream inputStreamF = f(this.f1178a);
            if (inputStreamF != null) {
                this.f1187j = i(inputStreamF);
            }
            c[] cVarArr = this.f1187j;
            if (cVarArr != null && j() && (bVarB = b(cVarArr, this.f1181d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public b l() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        c[] cVarArr = this.f1187j;
        byte[] bArr = this.f1181d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.F(byteArrayOutputStream, bArr);
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                this.f1180c.b(7, e5);
            } catch (IllegalStateException e6) {
                this.f1180c.b(8, e6);
            }
            if (!g.C(byteArrayOutputStream, bArr, cVarArr)) {
                this.f1180c.b(5, null);
                this.f1187j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f1188k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f1187j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f1188k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f1182e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e5) {
                k(6, e5);
                return false;
            } catch (IOException e6) {
                k(7, e6);
                return false;
            }
        } finally {
            this.f1188k = null;
            this.f1187j = null;
        }
    }
}
