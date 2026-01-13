package f2;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import b1.a0;
import i.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final r f1253a = new r(2);

    /* renamed from: b, reason: collision with root package name */
    public static final a0 f1254b = new a0(3);

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x0005, B:4:0x000c, B:6:0x0012, B:8:0x001f, B:10:0x0025, B:13:0x002c, B:15:0x0038, B:20:0x0042, B:22:0x0048, B:29:0x0080, B:23:0x0057, B:25:0x0065, B:28:0x0077, B:30:0x0083), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x0090, TRY_ENTER, TryCatch #0 {all -> 0x0090, blocks: (B:3:0x0005, B:4:0x000c, B:6:0x0012, B:8:0x001f, B:10:0x0025, B:13:0x002c, B:15:0x0038, B:20:0x0042, B:22:0x0048, B:29:0x0080, B:23:0x0057, B:25:0x0065, B:28:0x0077, B:30:0x0083), top: B:36:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static a0.m a(android.content.Context r8, java.util.List r9) {
        /*
            java.lang.String r0 = "FontProvider.getFontFamilyResult"
            o1.b.f(r0)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L90
            r0.<init>()     // Catch: java.lang.Throwable -> L90
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r9.size()     // Catch: java.lang.Throwable -> L90
            if (r2 >= r3) goto L83
            java.lang.Object r3 = r9.get(r2)     // Catch: java.lang.Throwable -> L90
            f2.c r3 = (f2.c) r3     // Catch: java.lang.Throwable -> L90
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L90
            r5 = 31
            r6 = 0
            if (r4 < r5) goto L57
            java.lang.String r4 = r3.f1259e     // Catch: java.lang.Throwable -> L90
            r3.a r5 = c2.d.f978a     // Catch: java.lang.Throwable -> L90
            if (r4 == 0) goto L3f
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Throwable -> L90
            if (r5 == 0) goto L2c
            goto L3f
        L2c:
            android.graphics.Typeface r5 = android.graphics.Typeface.create(r4, r1)     // Catch: java.lang.Throwable -> L90
            android.graphics.Typeface r7 = android.graphics.Typeface.DEFAULT     // Catch: java.lang.Throwable -> L90
            android.graphics.Typeface r7 = android.graphics.Typeface.create(r7, r1)     // Catch: java.lang.Throwable -> L90
            if (r5 == 0) goto L3f
            boolean r7 = r5.equals(r7)     // Catch: java.lang.Throwable -> L90
            if (r7 != 0) goto L3f
            goto L40
        L3f:
            r5 = r6
        L40:
            if (r5 == 0) goto L57
            android.graphics.fonts.Font r5 = c2.d.a(r5)     // Catch: java.lang.Throwable -> L90
            if (r5 == 0) goto L57
            f2.d r5 = new f2.d     // Catch: java.lang.Throwable -> L90
            java.lang.String r3 = r3.f1260f     // Catch: java.lang.Throwable -> L90
            r5.<init>(r4, r3)     // Catch: java.lang.Throwable -> L90
            f2.d[] r3 = new f2.d[]{r5}     // Catch: java.lang.Throwable -> L90
            r0.add(r3)     // Catch: java.lang.Throwable -> L90
            goto L80
        L57:
            android.content.pm.PackageManager r4 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L90
            android.content.res.Resources r5 = r8.getResources()     // Catch: java.lang.Throwable -> L90
            android.content.pm.ProviderInfo r4 = b(r4, r3, r5)     // Catch: java.lang.Throwable -> L90
            if (r4 != 0) goto L77
            a0.m r8 = new a0.m     // Catch: java.lang.Throwable -> L90
            r8.<init>()     // Catch: java.lang.Throwable -> L90
            r9 = 1
            r8.f23a = r9     // Catch: java.lang.Throwable -> L90
            java.util.List r9 = java.util.Collections.singletonList(r6)     // Catch: java.lang.Throwable -> L90
            r8.f24b = r9     // Catch: java.lang.Throwable -> L90
            android.os.Trace.endSection()
            return r8
        L77:
            java.lang.String r4 = r4.authority     // Catch: java.lang.Throwable -> L90
            f2.d[] r3 = c(r8, r3, r4)     // Catch: java.lang.Throwable -> L90
            r0.add(r3)     // Catch: java.lang.Throwable -> L90
        L80:
            int r2 = r2 + 1
            goto Lc
        L83:
            a0.m r8 = new a0.m     // Catch: java.lang.Throwable -> L90
            r8.<init>()     // Catch: java.lang.Throwable -> L90
            r8.f23a = r1     // Catch: java.lang.Throwable -> L90
            r8.f24b = r0     // Catch: java.lang.Throwable -> L90
            android.os.Trace.endSection()
            return r8
        L90:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.b.a(android.content.Context, java.util.List):a0.m");
    }

    public static ProviderInfo b(PackageManager packageManager, c cVar, Resources resources) {
        a0 a0Var = f1254b;
        r rVar = f1253a;
        o1.b.f("FontProvider.getProvider");
        try {
            List listE = cVar.f1258d;
            String str = cVar.f1255a;
            String str2 = cVar.f1256b;
            if (listE == null) {
                listE = a.a.E(resources, 0);
            }
            a aVar = new a();
            aVar.f1250a = str;
            aVar.f1251b = str2;
            aVar.f1252c = listE;
            ProviderInfo providerInfo = (ProviderInfo) rVar.a(aVar);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            Collections.sort(arrayList, a0Var);
            for (int i4 = 0; i4 < listE.size(); i4++) {
                ArrayList arrayList2 = new ArrayList((Collection) listE.get(i4));
                Collections.sort(arrayList2, a0Var);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i5), (byte[]) arrayList2.get(i5))) {
                            break;
                        }
                    }
                    rVar.b(aVar, providerInfoResolveContentProvider);
                    return providerInfoResolveContentProvider;
                }
            }
            Trace.endSection();
            return null;
        } finally {
            Trace.endSection();
        }
    }

    public static d[] c(Context context, c cVar, String str) {
        o1.b.f("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            Cursor cursorQuery = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                o1.b.f("ContentQueryWrapper.query");
                try {
                    String[] strArr2 = {cVar.f1257c};
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e4) {
                            Log.w("FontsProvider", "Unable to query the content provider", e4);
                        }
                    }
                    Trace.endSection();
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                        while (cursorQuery.moveToNext()) {
                            int i4 = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                            arrayList2.add(new d(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, i4));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    return (d[]) arrayList.toArray(new d[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th;
            }
        } finally {
        }
    }
}
