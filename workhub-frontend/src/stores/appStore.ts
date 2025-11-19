import { create } from 'zustand';

interface AppState {
  currentApp: string | null;
  isGenerating: boolean;
  setCurrentApp: (appId: string | null) => void;
  setGenerating: (generating: boolean) => void;
}

/**
 * 全局应用状态
 */
export const useAppStore = create<AppState>((set) => ({
  currentApp: null,
  isGenerating: false,
  setCurrentApp: (appId) => set({ currentApp: appId }),
  setGenerating: (generating) => set({ isGenerating: generating }),
}));
