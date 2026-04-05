//
//  ContentView.swift
//  Roasted
//
//  Created by Kartikey Chaudhary on 05/04/26.
//

import SwiftUI
import Foundation

// MARK: - App State
enum AppState {
    case welcome
    case setup
    case match
}

// MARK: - Color Palette (The Chaotic Sophisticate)
struct AppColors {
    static let primary = Color(hex: "#b90034")
    static let primaryContainer = Color(hex: "#ff7480")
    static let secondary = Color(hex: "#8a2ab9")
    static let surface = Color(hex: "#fff4f5")
    static let surfaceContainer = Color(hex: "#ffe1e7")
    static let errorContainer = Color(hex: "#f95630")
    static let darkSurface = Color(hex: "#18181b")
}

// MARK: - Models
struct ChatMessage: Identifiable, Equatable {
    let id = UUID()
    let text: String
}

// API Response Models
struct RandomUserResponse: Codable {
    struct Result: Codable {
        struct Name: Codable { let first: String; let last: String }
        struct Dob: Codable { let age: Int }
        let name: Name
        let dob: Dob
    }
    let results: [Result]
}

struct YesNoResponse: Codable { let answer: String }
struct KanyeResponse: Codable { let quote: String }
struct GeekJokeResponse: Codable { let joke: String }
struct TriviaResponse: Codable {
    struct Result: Codable { let question: String }
    let results: [Result]
}
struct InsultResponse: Codable { let insult: String }
struct AdviceResponse: Codable {
    struct Slip: Codable { let advice: String }
    let slip: Slip
}
struct DadJokeResponse: Codable { let joke: String }

// MARK: - View Model
@MainActor
class DatingViewModel: ObservableObject {
    @Published var currentState: AppState = .welcome
    @Published var userName: String = ""
    @Published var petPreference: String = "Any"
    @Published var genderPreference: String = "Any"
    
    @Published var matchName: String = ""
    @Published var matchAge: Int = 0
    @Published var isHostile: Bool = false
    @Published var chatHistory: [ChatMessage] = []
    @Published var isLoading: Bool = false
    
    let pets = ["Dog", "Cat", "Any", "None"]
    let genders = ["Men", "Women", "Anyone"]
    
    func findMatch() async {
        print("🔍 Finding a new match...")
        isLoading = true
        currentState = .match
        chatHistory.removeAll()
        
        do {
            // 1. Fetch Random User
            let userUrl = URL(string: "https://randomuser.me/api/")!
            let (userData, _) = try await URLSession.shared.data(from: userUrl)
            let userRes = try JSONDecoder().decode(RandomUserResponse.self, from: userData)
            self.matchName = userRes.results.first?.name.first ?? "Mystery"
            self.matchAge = userRes.results.first?.dob.age ?? 99
            
            // 2. Fetch Yes/No API for Hostility
            let yesNoUrl = URL(string: "https://yesno.wtf/api")!
            let (yesNoData, _) = try await URLSession.shared.data(from: yesNoUrl)
            let yesNoRes = try JSONDecoder().decode(YesNoResponse.self, from: yesNoData)
            
            self.isHostile = (yesNoRes.answer == "no")
            
            // 3. Generate Initial Chat Message
            await generateChatMessage()
            
        } catch {
            print("❌ Error fetching match: \(error.localizedDescription)")
            self.chatHistory.append(ChatMessage(text: "The servers are crying right now. Try again."))
        }
        isLoading = false
    }
    
    func generateChatMessage() async {
        do {
            var newMessage = ""
            if isHostile {
                let randomChoice = Int.random(in: 0...2)
                if randomChoice == 0 {
                    let url = URL(string: "https://evilinsult.com/generate_insult.php?lang=en&type=json")!
                    let (data, _) = try await URLSession.shared.data(from: url)
                    newMessage = try JSONDecoder().decode(InsultResponse.self, from: data).insult
                } else if randomChoice == 1 {
                    let url = URL(string: "https://api.adviceslip.com/advice")!
                    let (data, _) = try await URLSession.shared.data(from: url)
                    newMessage = "Unsolicited advice: \(try JSONDecoder().decode(AdviceResponse.self, from: data).slip.advice)"
                } else {
                    var req = URLRequest(url: URL(string: "https://icanhazdadjoke.com/")!)
                    req.addValue("application/json", forHTTPHeaderField: "Accept")
                    let (data, _) = try await URLSession.shared.data(for: req)
                    newMessage = "*Sigh* \(try JSONDecoder().decode(DadJokeResponse.self, from: data).joke)"
                }
            } else {
                let randomChoice = Int.random(in: 0...2)
                if randomChoice == 0 {
                    let url = URL(string: "https://api.kanye.rest")!
                    let (data, _) = try await URLSession.shared.data(from: url)
                    newMessage = "\"\(try JSONDecoder().decode(KanyeResponse.self, from: data).quote)\" - Me, right now."
                } else if randomChoice == 1 {
                    let url = URL(string: "https://geek-jokes.sameerkumar.website/api?format=json")!
                    let (data, _) = try await URLSession.shared.data(from: url)
                    newMessage = "Lemme tell you a joke: \(try JSONDecoder().decode(GeekJokeResponse.self, from: data).joke)"
                } else {
                    let url = URL(string: "https://opentdb.com/api.php?amount=1")!
                    let (data, _) = try await URLSession.shared.data(from: url)
                    let rawQuestion = try JSONDecoder().decode(TriviaResponse.self, from: data).results.first?.question ?? "Can you guess?"
                    newMessage = "Trivia time! \(rawQuestion.replacingOccurrences(of: "&quot;", with: "\"").replacingOccurrences(of: "&#039;", with: "'"))"
                }
            }
            
            withAnimation(.spring()) {
                self.chatHistory.append(ChatMessage(text: newMessage))
            }
            
        } catch {
            withAnimation {
                self.chatHistory.append(ChatMessage(text: "*stares blankly at you*"))
            }
        }
    }
}

// MARK: - Main Content View
struct ContentView: View {
    @StateObject private var viewModel = DatingViewModel()
    @AppStorage("isDarkMode") private var isDarkMode = false
    
    var body: some View {
        ZStack {
            // Background
            Image(isDarkMode ? "DarkBackgroundWallpaper" : "LightBackgroundWallpaper")
                .resizable()
                .ignoresSafeArea()
                .aspectRatio(contentMode: .fill)
            
            VStack(spacing: 0) {
                // Header (Pinned)
                HStack {
                    Image("Logo")
                        .resizable()
                        .padding(.leading)
                        .frame(width: 40, height: 40)
                        .clipShape(Circle())
                    
                    
                    Text("ROASTED")
                        .font(.title)
                        .fontWeight(.heavy)
                        .multilineTextAlignment(.center)
                        .italic()
                    
                        .foregroundColor(.red)
                        .padding(.leading)
                    
                    Spacer()
                    
                    Button(action: {
                        isDarkMode.toggle()
                    }) {
                        Image(systemName: isDarkMode ? "moon.fill" : "sun.max.fill")
                            .foregroundColor(AppColors.primary)
                            .font(.title2)
                    }
                }
                .padding(.horizontal, 20)
                .padding(.vertical, 12)
                .background(.ultraThinMaterial)
                
                // Scrollable Content
                ScrollView(showsIndicators: false) {
                    VStack {
                        switch viewModel.currentState {
                        case .welcome:
                            WelcomeView(viewModel: viewModel)
                        case .setup:
                            SetupView(viewModel: viewModel)
                        case .match:
                            MatchView(viewModel: viewModel)
                        }
                    }
                    .padding(20)
                }
            }
        }
        .preferredColorScheme(isDarkMode ? .dark : .light)
    }
}

// MARK: - Welcome View
struct WelcomeView: View {
    @ObservedObject var viewModel: DatingViewModel
    
    var body: some View {
        VStack(spacing: 30) {
            Spacer().frame(height: 60)
            
            ZStack(alignment: .topTrailing) {
                Text("Welcome\nTo The\nChaos")
                    .font(.system(size: 56, weight: .black))
                    .multilineTextAlignment(.center)
                    .foregroundColor(AppColors.primary)
                
                Text("Matches are roasting")
                    .font(.caption)
                    .bold()
                    .padding(.horizontal, 8)
                    .padding(.vertical, 4)
                    .background(AppColors.errorContainer)
                    .foregroundColor(.white)
                    .rotationEffect(.degrees(12))
                    .offset(x: 20, y: -20)
            }
            
            Text("The dating app that’s 10% love and 90% character assassination. Ready to find your match?")
                .multilineTextAlignment(.center)
                .padding(.horizontal)
                .frame(width: 2.0, height: 2.0)
            
            Button(action: {
                withAnimation { viewModel.currentState = .setup }
            }) {
                Text("Find Your Chaos")
                    .font(.title2).bold()
                    .foregroundColor(.white)
                    .padding()
                    .frame(maxWidth: .infinity)
                    .background(LinearGradient(colors: [AppColors.primary, AppColors.primaryContainer], startPoint: .leading, endPoint: .trailing))
                    .cornerRadius(30)
            }
            .padding(.horizontal, 20)
            
            Spacer()
        }
        .padding(20)
        .background(.ultraThinMaterial)
        .cornerRadius(24)
    }
}

// MARK: - Setup View
struct SetupView: View {
    @ObservedObject var viewModel: DatingViewModel
    @State private var showAgeWarning = false
    
    var body: some View {
        VStack(alignment: .leading, spacing: 24) {
            Text("The Interrogation")
                .font(.largeTitle).bold()
            
            // Name
            VStack(alignment: .leading) {
                Text("LEGAL ALIAS").font(.caption).bold()
                TextField("What do people scream at you?", text: $viewModel.userName)
                    .padding()
                    .background(Color.white.opacity(0.5))
                    .cornerRadius(16)
            }
            
            // Pet
            VStack(alignment: .leading) {
                Text("PET PREFERENCE").font(.caption).bold()
                Picker("Pet", selection: $viewModel.petPreference) {
                    ForEach(viewModel.pets, id: \.self) { Text($0) }
                }
                .pickerStyle(SegmentedPickerStyle())
            }
            
            // Gender
            VStack(alignment: .leading) {
                Text("SEEKING").font(.caption).bold()
                Picker("Gender", selection: $viewModel.genderPreference) {
                    ForEach(viewModel.genders, id: \.self) { Text($0) }
                }
                .pickerStyle(SegmentedPickerStyle())
            }
            
            // Fake Age Input
            VStack(alignment: .leading) {
                Text("YOUR AGE").font(.caption).bold()
                Button(action: {
                    withAnimation { showAgeWarning.toggle() }
                }) {
                    HStack {
                        Text("??")
                            .foregroundColor(.primary)
                        Spacer()
                        if showAgeWarning {
                            Text("sorry, but we really wanna decide that for you 👉👈")
                                .font(.system(size: 10, weight: .bold))
                                .padding(8)
                                .background(AppColors.primaryContainer)
                                .foregroundColor(.white)
                                .cornerRadius(8)
                                .rotationEffect(.degrees(3))
                                .transition(.scale)
                        }
                    }
                    .padding()
                    .background(Color.white.opacity(0.5))
                    .cornerRadius(16)
                }
            }
            
            Button(action: {
                Task { await viewModel.findMatch() }
            }) {
                Text("Generate My Doom")
                    .font(.headline)
                    .foregroundColor(.white)
                    .padding()
                    .frame(maxWidth: .infinity)
                    .background(AppColors.secondary)
                    .cornerRadius(20)
            }
            .padding(.top, 10)
        }
        .padding(24)
        .background(.ultraThinMaterial)
        .cornerRadius(24)
    }
}

// MARK: - Match View
struct MatchView: View {
    @ObservedObject var viewModel: DatingViewModel
    
    var body: some View {
        VStack(spacing: 20) {
            if viewModel.isLoading {
                ProgressView("Conjuring your soulmate...")
                    .padding(30)
                    .background(.ultraThinMaterial)
                    .cornerRadius(16)
            } else {
                
                // Profile Card
                ZStack(alignment: .topLeading) {
                    VStack {
                        ZStack(alignment: .bottomTrailing) {
                            
                            // 1. The Avatar
                            AsyncImage(url: URL(string: "https://api.dicebear.com/7.x/pixel-art/png?seed=\(viewModel.matchName)")) { image in
                                image
                                    .resizable()
                                    .scaledToFill()
                            } placeholder: {
                                Color.gray.opacity(0.2)
                            }
                            .frame(width: 260, height: 260)
                            .background(Color.white)
                            .clipShape(RoundedRectangle(cornerRadius: 24))
                            
                            // 2. The Custom Frame
                            Image("FrameForProfiles")
                                .resizable()
                                .scaledToFill()
                                .frame(width: 260, height: 260)
                                .blendMode(.screen)
                                .opacity(0.9)
                                .clipShape(RoundedRectangle(cornerRadius: 24))
                                .allowsHitTesting(false)
                            
                            // 3. Pet Overlay
                            if viewModel.petPreference == "Dog" || viewModel.petPreference == "Cat" {
                                Text(viewModel.petPreference == "Dog" ? "🐶" : "🐱")
                                    .font(.title)
                                    .padding(8)
                                    .background(Color.white)
                                    .clipShape(Circle())
                                    .shadow(radius: 5)
                                    .offset(x: -10, y: -10)
                            }
                        }
                        .padding(.top, 16)
                        
                        // Name and Age
                        HStack(alignment: .bottom) {
                            Text(viewModel.matchName)
                                .font(.system(size: 36, weight: .black))
                                .minimumScaleFactor(0.5)
                                .lineLimit(1)
                            Text("/ \(viewModel.matchAge)")
                                .font(.title3).bold()
                                .foregroundColor(AppColors.secondary)
                            Spacer()
                        }
                        .padding(.horizontal)
                        
                        // Hostility Status
                        HStack {
                            Image(systemName: viewModel.isHostile ? "exclamationmark.triangle.fill" : "heart.fill")
                                .foregroundColor(viewModel.isHostile ? AppColors.primary : .green)
                            Text(viewModel.isHostile ? "Your match seems hostile or maybe boring." : "Target seems like a nice person.")
                                .font(.caption).bold()
                                .minimumScaleFactor(0.8)
                            Spacer()
                        }
                        .padding()
                        .background(Color.white.opacity(0.6))
                        .cornerRadius(12)
                        .padding(.horizontal)
                        .padding(.bottom)
                    }
                    .background(.ultraThinMaterial)
                    .cornerRadius(24)
                    
                    // "Red Flag" / "Green Flag" Overlay
                    Text(viewModel.isHostile ? "RED FLAG" : "GREEN FLAG")
                        .font(.caption).bold()
                        .foregroundColor(.white)
                        .padding(6)
                        .background(viewModel.isHostile ? AppColors.primary : Color.green)
                        .rotationEffect(.degrees(-10))
                        .offset(x: -10, y: -10)
                }
                
                // Open Chat Area
                VStack(alignment: .leading, spacing: 16) {
                    HStack {
                        Image(systemName: "message.fill")
                        Text("Chat Log")
                    }.font(.headline).foregroundColor(AppColors.primary)
                    
                    // Scrollable Chat History
                    ScrollViewReader { proxy in
                        ScrollView {
                            VStack(alignment: .leading, spacing: 10) {
                                ForEach(viewModel.chatHistory) { message in
                                    Text(message.text)
                                        .padding()
                                        .background(Color.white.opacity(0.8))
                                        .cornerRadius(16, corners: [.topRight, .bottomLeft, .bottomRight])
                                        .foregroundColor(.black)
                                        .id(message.id)
                                }
                            }
                            .frame(maxWidth: .infinity, alignment: .leading)
                        }
                        .frame(height: 180)
                        .onChange(of: viewModel.chatHistory) { _ in
                            if let last = viewModel.chatHistory.last {
                                withAnimation { proxy.scrollTo(last.id, anchor: .bottom) }
                            }
                        }
                    }
                    
                    // Action Buttons
                    VStack(spacing: 12) {
                        Button(action: {
                            Task { await viewModel.generateChatMessage() }
                        }) {
                            Text("Poke them")
                                .font(.subheadline).bold()
                                .foregroundColor(.white)
                                .padding([.leading, .bottom, .trailing])
                                .frame(maxWidth: .infinity)
                                .background(AppColors.primaryContainer)
                                .cornerRadius(12)
                        }
                        
                        Button(action: {
                            Task { await viewModel.findMatch() }
                        }) {
                            Text("Find a new match")
                                .font(.subheadline).bold()
                                .foregroundColor(AppColors.primary)
                                .padding()
                                .frame(maxWidth: .infinity)
                                .background(Color.white.opacity(0.5))
                                .cornerRadius(12)
                                .overlay(
                                    RoundedRectangle(cornerRadius: 12)
                                        .stroke(AppColors.primaryContainer, lineWidth: 2)
                                )
                        }
                    }
                }
                .padding(20)
                .background(.ultraThinMaterial)
                .cornerRadius(24)
            }
        }
    }
}

// MARK: - Helpers
extension View {
    func cornerRadius(_ radius: CGFloat, corners: UIRectCorner) -> some View {
        clipShape( RoundedCorner(radius: radius, corners: corners) )
    }
}

struct RoundedCorner: Shape {
    var radius: CGFloat = .infinity
    var corners: UIRectCorner = .allCorners

    func path(in rect: CGRect) -> Path {
        let path = UIBezierPath(roundedRect: rect, byRoundingCorners: corners, cornerRadii: CGSize(width: radius, height: radius))
        return Path(path.cgPath)
    }
}

extension Color {
    init(hex: String) {
        let hex = hex.trimmingCharacters(in: CharacterSet.alphanumerics.inverted)
        var int: UInt64 = 0
        Scanner(string: hex).scanHexInt64(&int)
        let a, r, g, b: UInt64
        switch hex.count {
        case 3:
            (a, r, g, b) = (255, (int >> 8) * 17, (int >> 4 & 0xF) * 17, (int & 0xF) * 17)
        case 6:
            (a, r, g, b) = (255, int >> 16, int >> 8 & 0xFF, int & 0xFF)
        case 8:
            (a, r, g, b) = (int >> 24, int >> 16 & 0xFF, int >> 8 & 0xFF, int & 0xFF)
        default:
            (a, r, g, b) = (1, 1, 1, 0)
        }
        self.init(.sRGB, red: Double(r) / 255, green: Double(g) / 255, blue:  Double(b) / 255, opacity: Double(a) / 255)
    }
}

#Preview {
    ContentView()
}
